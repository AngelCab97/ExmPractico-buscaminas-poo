package buscaminas.vista;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Scanner;

import buscaminas.modelo.Jugador;
import buscaminas.modelo.Tablero;

public class VistaConsola {

	private final Scanner scanner;
	private final PrintStream salida;

	public VistaConsola() {
		this(new Scanner(System.in), System.out);
	}

	public VistaConsola(Scanner scanner, PrintStream salida) {
		this.scanner = scanner;
		this.salida = salida;
	}

	public void mostrarBienvenida() {
		salida.println("=========================================");
		salida.println("          BUSCAMINAS EN CONSOLA          ");
		salida.println("=========================================");
	}

	public void mostrarMenuPrincipal() {
		salida.println();
		salida.println("--- MENU PRINCIPAL ---");
		salida.println("1. Nueva partida");
		salida.println("2. Cargar partida guardada");
		salida.println("3. Salir");
	}

	public void mostrarMenuAcciones() {
		salida.println();
		salida.println("--- ACCIONES ---");
		salida.println("1. Descubrir casilla (ej: A5)");
		salida.println("2. Marcar / Desmarcar casilla (ej: A5)");
		salida.println("3. Guardar partida");
		salida.println("4. Volver al menu principal");
	}

	public void mostrarEstadoJuego(Jugador jugador, Tablero tablero) {
		salida.println();
		salida.printf("Jugador: %s | Movimientos: %d | Minas: %d | Marcadas: %d | Seguras restantes: %d%n",
				jugador.getNombre(),
				jugador.getMovimientos(),
				tablero.contarMinas(),
				tablero.contarMarcadas(),
				tablero.contarCasillasSegurasRestantes());
	}

	public void mostrarTablero(Tablero tablero, boolean revelarTodo) {
		salida.println();
		salida.print("    ");
		for (int c = 1; c <= Tablero.COLUMNAS; c++) {
			salida.printf(" %2d ", c);
		}
		salida.println();
		imprimirSeparadorHorizontal();

		for (int f = 0; f < Tablero.FILAS; f++) {
			char letraFila = (char) ('A' + f);
			salida.printf("  %c |", letraFila);
			for (int c = 0; c < Tablero.COLUMNAS; c++) {
				char simbolo = tablero.getCasilla(f, c).obtenerSimbolo(revelarTodo);
				salida.printf(" %c |", simbolo);
			}
			salida.println();
			imprimirSeparadorHorizontal();
		}
		salida.println("Leyenda: [.] Cubierta | [V] Vacia | [1-8] Minas cerca | [M] Marcada | [X] Mina");
	}

	private void imprimirSeparadorHorizontal() {
		salida.print("    +");
		for (int c = 0; c < Tablero.COLUMNAS; c++) {
			salida.print("---+");
		}
		salida.println();
	}

	public void mostrarResultadoFinal(Jugador jugador, boolean victoria) {
		salida.println();
		if (victoria) {
			salida.println("=========================================");
			salida.printf("  FELICIDADES %s! GANASTE LA PARTIDA%n", jugador.getNombre().toUpperCase());
			salida.printf("  Movimientos realizados: %d%n", jugador.getMovimientos());
			salida.println("=========================================");
		} else {
			salida.println("=========================================");
			salida.printf("  FIN DEL JUEGO, %s. PISASTE UNA MINA.%n", jugador.getNombre().toUpperCase());
			salida.printf("  Movimientos realizados: %d%n", jugador.getMovimientos());
			salida.println("=========================================");
		}
	}

	public int leerOpcionNumerica(String mensaje) {
		salida.print(mensaje);
		try {
			int opcion = scanner.nextInt();
			scanner.nextLine();
			return opcion;
		} catch (InputMismatchException e) {
			scanner.nextLine();
			throw e;
		}
	}

	public String leerTexto(String mensaje) {
		salida.print(mensaje);
		return scanner.nextLine();
	}

	public void mostrarMensaje(String mensaje) {
		salida.println(mensaje);
	}

	public void mostrarError(String mensaje) {
		salida.println("[ERROR] " + mensaje);
	}
}
