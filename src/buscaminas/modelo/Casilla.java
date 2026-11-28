package buscaminas.modelo;

import java.io.Serializable;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;

public abstract class Casilla implements Marcable, Serializable {

	private static final long serialVersionUID = 1L;

	private final int fila;
	private final int columna;
	protected boolean descubierta;
	protected boolean marcada;

	protected Casilla(int fila, int columna) {
		this.fila = fila;
		this.columna = columna;
		this.descubierta = false;
		this.marcada = false;
	}

	public int getFila() {
		return fila;
	}

	public int getColumna() {
		return columna;
	}

	public boolean estaDescubierta() {
		return descubierta;
	}

	@Override
	public boolean estaMarcada() {
		return marcada;
	}

	@Override
	public void alternarMarca() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public void descubrir() throws CasillaYaDescubiertaException, CasillaMarcadaException {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public char obtenerSimbolo(boolean revelarTodo) {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public abstract boolean esMina();

	protected abstract char obtenerSimboloDescubierto();
}
