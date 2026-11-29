package buscaminas.modelo;

import java.io.Serializable;

public class Jugador implements Serializable {

	private static final long serialVersionUID = 1L;

	private String nombre;
	private int movimientos;

	public Jugador(String nombre) {
		setNombre(nombre);
		this.movimientos = 0;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre del jugador no puede estar vacio.");
		}
		this.nombre = nombre.trim();
	}

	public int getMovimientos() {
		return movimientos;
	}

	public void incrementarMovimientos() {
		movimientos++;
	}

	public void reiniciarMovimientos() {
		movimientos = 0;
	}
}
