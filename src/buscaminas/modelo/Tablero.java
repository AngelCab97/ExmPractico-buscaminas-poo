package buscaminas.modelo;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.function.Predicate;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CoordenadaInvalidaException;

public class Tablero implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final int FILAS = 10;
	public static final int COLUMNAS = 10;
	public static final int TOTAL_MINAS = 10;

	private final Casilla[][] casillas;
	private boolean juegoTerminado;
	private boolean victoria;

	public Tablero() {
		this(new Random());
	}

	public Tablero(Random generador) {
		this.casillas = new Casilla[FILAS][COLUMNAS];
		this.juegoTerminado = false;
		this.victoria = false;
		Random random = generador != null ? generador : new Random();
		inicializarDesdeMapa(generarMapaMinasAleatorio(random));
	}

	public Tablero(boolean[][] mapaMinas) {
		this.casillas = new Casilla[FILAS][COLUMNAS];
		this.juegoTerminado = false;
		this.victoria = false;
		validarMapaMinas(mapaMinas);
		inicializarDesdeMapa(mapaMinas);
	}

	private boolean[][] generarMapaMinasAleatorio(Random generador) {
		boolean[][] mapa = new boolean[FILAS][COLUMNAS];
		int colocadas = 0;
		while (colocadas < TOTAL_MINAS) {
			int fila = generador.nextInt(FILAS);
			int columna = generador.nextInt(COLUMNAS);
			if (!mapa[fila][columna]) {
				mapa[fila][columna] = true;
				colocadas++;
			}
		}
		return mapa;
	}

	private void validarMapaMinas(boolean[][] mapaMinas) {
		if (mapaMinas == null || mapaMinas.length != FILAS) {
			throw new IllegalArgumentException("El mapa de minas debe tener " + FILAS + " filas.");
		}
		for (boolean[] fila : mapaMinas) {
			if (fila == null || fila.length != COLUMNAS) {
				throw new IllegalArgumentException("Cada fila del mapa debe tener " + COLUMNAS + " columnas.");
			}
		}
	}

	private void inicializarDesdeMapa(boolean[][] mapaMinas) {
		for (int f = 0; f < FILAS; f++) {
			for (int c = 0; c < COLUMNAS; c++) {
				casillas[f][c] = mapaMinas[f][c] ? new CasillaMina(f, c) : new CasillaSegura(f, c);
			}
		}
		calcularMinasAdyacentes();
	}

	private void calcularMinasAdyacentes() {
		for (int f = 0; f < FILAS; f++) {
			for (int c = 0; c < COLUMNAS; c++) {
				if (!casillas[f][c].esMina()) {
					((CasillaSegura) casillas[f][c]).setMinasAlrededor(contarMinasVecinas(f, c));
				}
			}
		}
	}

	private int contarMinasVecinas(int fila, int columna) {
		int minas = 0;
		for (Casilla vecina : obtenerVecinas(fila, columna)) {
			if (vecina.esMina()) {
				minas++;
			}
		}
		return minas;
	}

	private List<Casilla> obtenerVecinas(int fila, int columna) {
		List<Casilla> vecinas = new ArrayList<>(8);
		for (int df = -1; df <= 1; df++) {
			for (int dc = -1; dc <= 1; dc++) {
				if (df == 0 && dc == 0) {
					continue;
				}
				int nf = fila + df;
				int nc = columna + dc;
				if (estaDentro(nf, nc)) {
					vecinas.add(casillas[nf][nc]);
				}
			}
		}
		return vecinas;
	}

	private boolean estaDentro(int fila, int columna) {
		return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
	}

	public Casilla getCasilla(int fila, int columna) {
		return casillas[fila][columna];
	}

	public boolean descubrirCasilla(int fila, int columna)
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		Casilla casilla = casillas[fila][columna];
		casilla.descubrir();

		if (casilla.esMina()) {
			juegoTerminado = true;
			victoria = false;
			return true;
		}

		if (((CasillaSegura) casilla).getMinasAlrededor() == 0) {
			revelarVecinosEnCascada(fila, columna);
		}

		if (contarCasillasSegurasRestantes() == 0) {
			juegoTerminado = true;
			victoria = true;
		}
		return false;
	}

	private void revelarVecinosEnCascada(int filaInicial, int columnaInicial) {
		Queue<int[]> cola = new ArrayDeque<>();
		cola.add(new int[] { filaInicial, columnaInicial });

		while (!cola.isEmpty()) {
			int[] actual = cola.poll();
			for (Casilla vecina : obtenerVecinas(actual[0], actual[1])) {
				if (vecina.esMina() || vecina.estaDescubierta() || vecina.estaMarcada()) {
					continue;
				}
				try {
					vecina.descubrir();
				} catch (CasillaYaDescubiertaException | CasillaMarcadaException e) {
					continue;
				}
				if (((CasillaSegura) vecina).getMinasAlrededor() == 0) {
					cola.add(new int[] { vecina.getFila(), vecina.getColumna() });
				}
			}
		}
	}

	public void alternarMarca(int fila, int columna) throws CasillaYaDescubiertaException {
		Casilla casilla = casillas[fila][columna];
		if (casilla.estaDescubierta()) {
			throw new CasillaYaDescubiertaException("No puedes marcar una casilla que ya fue descubierta.");
		}
		casilla.alternarMarca();
	}

	public boolean esJuegoTerminado() {
		return juegoTerminado;
	}

	public boolean esVictoria() {
		return victoria;
	}

	public int contarMinas() {
		return contarCasillas(Casilla::esMina);
	}

	public int contarMarcadas() {
		return contarCasillas(Casilla::estaMarcada);
	}

	public int contarCasillasSegurasRestantes() {
		return contarCasillas(casilla -> !casilla.esMina() && !casilla.estaDescubierta());
	}

	private int contarCasillas(Predicate<Casilla> condicion) {
		int total = 0;
		for (Casilla[] fila : casillas) {
			for (Casilla casilla : fila) {
				if (condicion.test(casilla)) {
					total++;
				}
			}
		}
		return total;
	}

	public static int[] parsearCoordenada(String entrada) throws CoordenadaInvalidaException {
		if (entrada == null) {
			throw new CoordenadaInvalidaException("La coordenada no puede ser nula.");
		}
		String limpia = entrada.trim().toUpperCase();
		if (limpia.length() < 2 || limpia.length() > 3) {
			throw new CoordenadaInvalidaException(
					"Formato invalido. Usa letra de fila (A-J) y columna (1-10), por ejemplo A5.");
		}

		char letraFila = limpia.charAt(0);
		if (letraFila < 'A' || letraFila >= 'A' + FILAS) {
			throw new CoordenadaInvalidaException("Fila fuera de rango. Debe estar entre A y J.");
		}

		int columnaUsuario;
		try {
			columnaUsuario = Integer.parseInt(limpia.substring(1));
		} catch (NumberFormatException e) {
			throw new CoordenadaInvalidaException("Columna invalida. Debe ser un numero entre 1 y 10.", e);
		}

		if (columnaUsuario < 1 || columnaUsuario > COLUMNAS) {
			throw new CoordenadaInvalidaException("Columna fuera de rango. Debe estar entre 1 y 10.");
		}

		return new int[] { letraFila - 'A', columnaUsuario - 1 };
	}
}
