package buscaminas.modelo;

import java.io.Serializable;
import java.util.Random;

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
	}

	public Tablero(boolean[][] mapaMinas) {
		this.casillas = new Casilla[FILAS][COLUMNAS];
		this.juegoTerminado = false;
		this.victoria = false;
	}

	public Casilla getCasilla(int fila, int columna) {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public boolean descubrirCasilla(int fila, int columna)
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public void alternarMarca(int fila, int columna) throws CasillaYaDescubiertaException {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public boolean esJuegoTerminado() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public boolean esVictoria() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public int contarMinas() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public int contarMarcadas() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public int contarCasillasSegurasRestantes() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public static int[] parsearCoordenada(String entrada) throws CoordenadaInvalidaException {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}
}
