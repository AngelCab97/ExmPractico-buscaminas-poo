package buscaminas.modelo;

import java.io.Serializable;

public class EstadoPartida implements Serializable {

	private static final long serialVersionUID = 1L;

	private final Jugador jugador;
	private final Tablero tablero;

	public EstadoPartida(Jugador jugador, Tablero tablero) {
		if (jugador == null || tablero == null) {
			throw new IllegalArgumentException("El jugador y el tablero son obligatorios.");
		}
		this.jugador = jugador;
		this.tablero = tablero;
	}

	public Jugador getJugador() {
		return jugador;
	}

	public Tablero getTablero() {
		return tablero;
	}
}
