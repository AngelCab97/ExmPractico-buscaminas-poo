package buscaminas.controlador;

import java.util.InputMismatchException;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CoordenadaInvalidaException;
import buscaminas.excepciones.PersistenciaException;
import buscaminas.modelo.EstadoPartida;
import buscaminas.modelo.Jugador;
import buscaminas.modelo.Tablero;
import buscaminas.persistencia.GestorArchivos;
import buscaminas.persistencia.IGestorPersistencia;
import buscaminas.vista.VistaConsola;

public class ControladorJuego {

	private final VistaConsola vista;
	private final IGestorPersistencia<EstadoPartida> gestorPersistencia;
	private final String rutaGuardado;

	public ControladorJuego() {
		this(new VistaConsola(), new GestorArchivos(), GestorArchivos.RUTA_POR_DEFECTO);
	}

	public ControladorJuego(VistaConsola vista, IGestorPersistencia<EstadoPartida> gestorPersistencia,
			String rutaGuardado) {
		this.vista = vista;
		this.gestorPersistencia = gestorPersistencia;
		this.rutaGuardado = rutaGuardado;
	}

	public void iniciar() {
		vista.mostrarBienvenida();
		boolean ejecutando = true;

		while (ejecutando) {
			vista.mostrarMenuPrincipal();
			int opcion;
			try {
				opcion = vista.leerOpcionNumerica("Elige una opcion: ");
			} catch (InputMismatchException e) {
				vista.mostrarError("Debes ingresar un numero valido.");
				continue;
			}

			switch (opcion) {
				case 1 -> iniciarNuevaPartida();
				case 2 -> cargarPartidaGuardada();
				case 3 -> {
					vista.mostrarMensaje("Gracias por jugar Buscaminas. Hasta pronto!");
					ejecutando = false;
				}
				default -> vista.mostrarError("Opcion fuera de rango. Elige entre 1 y 3.");
			}
		}
	}

	private void iniciarNuevaPartida() {
		Jugador jugador = solicitarJugador();
		Tablero tablero = new Tablero();
		jugarPartida(new EstadoPartida(jugador, tablero));
	}

	private Jugador solicitarJugador() {
		while (true) {
			String nombre = vista.leerTexto("Ingresa tu nombre: ");
			try {
				return new Jugador(nombre);
			} catch (IllegalArgumentException e) {
				vista.mostrarError(e.getMessage());
			}
		}
	}

	private void cargarPartidaGuardada() {
		try {
			EstadoPartida estado = gestorPersistencia.cargar(rutaGuardado);
			vista.mostrarMensaje("Partida cargada correctamente. Continuando juego de "
					+ estado.getJugador().getNombre() + ".");
			jugarPartida(estado);
		} catch (PersistenciaException e) {
			vista.mostrarError(e.getMessage());
		}
	}

	private void jugarPartida(EstadoPartida estado) {
		Jugador jugador = estado.getJugador();
		Tablero tablero = estado.getTablero();

		while (!tablero.esJuegoTerminado()) {
			vista.mostrarEstadoJuego(jugador, tablero);
			vista.mostrarTablero(tablero, false);
			vista.mostrarMenuAcciones();

			int opcion;
			try {
				opcion = vista.leerOpcionNumerica("Elige una accion: ");
			} catch (InputMismatchException e) {
				vista.mostrarError("Debes ingresar un numero valido.");
				continue;
			}

			switch (opcion) {
				case 1 -> ejecutarDescubrir(jugador, tablero);
				case 2 -> ejecutarMarcar(tablero);
				case 3 -> guardarPartida(estado);
				case 4 -> {
					vista.mostrarMensaje("Regresando al menu principal...");
					return;
				}
				default -> vista.mostrarError("Opcion fuera de rango. Elige entre 1 y 4.");
			}
		}

		vista.mostrarEstadoJuego(jugador, tablero);
		vista.mostrarTablero(tablero, true);
		vista.mostrarResultadoFinal(jugador, tablero.esVictoria());
	}

	private void ejecutarDescubrir(Jugador jugador, Tablero tablero) {
		String entrada = vista.leerTexto("Coordenada a descubrir (ej: A5): ");
		try {
			int[] coords = Tablero.parsearCoordenada(entrada);
			boolean pisoMina = tablero.descubrirCasilla(coords[0], coords[1]);
			jugador.incrementarMovimientos();
			if (pisoMina) {
				vista.mostrarError("BOOM! Encontraste una mina en " + entrada.trim().toUpperCase() + ".");
			}
		} catch (CoordenadaInvalidaException | ArrayIndexOutOfBoundsException | CasillaYaDescubiertaException
				| CasillaMarcadaException e) {
			vista.mostrarError(e.getMessage());
		}
	}

	private void ejecutarMarcar(Tablero tablero) {
		String entrada = vista.leerTexto("Coordenada a marcar/desmarcar (ej: A5): ");
		try {
			int[] coords = Tablero.parsearCoordenada(entrada);
			tablero.alternarMarca(coords[0], coords[1]);
			boolean marcada = tablero.getCasilla(coords[0], coords[1]).estaMarcada();
			vista.mostrarMensaje(marcada ? "Casilla marcada con bandera [M]." : "Marca retirada de la casilla.");
		} catch (CoordenadaInvalidaException | ArrayIndexOutOfBoundsException | CasillaYaDescubiertaException e) {
			vista.mostrarError(e.getMessage());
		}
	}

	private void guardarPartida(EstadoPartida estado) {
		try {
			gestorPersistencia.guardar(estado, rutaGuardado);
			vista.mostrarMensaje("Partida guardada correctamente en " + rutaGuardado + ".");
		} catch (PersistenciaException e) {
			vista.mostrarError(e.getMessage());
		}
	}
}
