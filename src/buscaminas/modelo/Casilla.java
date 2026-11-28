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
		if (!descubierta) {
			marcada = !marcada;
		}
	}

	public void descubrir() throws CasillaYaDescubiertaException, CasillaMarcadaException {
		if (descubierta) {
			throw new CasillaYaDescubiertaException(
					"La casilla " + formatearCoordenada() + " ya fue descubierta.");
		}
		if (marcada) {
			throw new CasillaMarcadaException(
					"La casilla " + formatearCoordenada() + " esta marcada. Desmarcala primero.");
		}
		descubierta = true;
	}

	public char obtenerSimbolo(boolean revelarTodo) {
		if (descubierta) {
			return obtenerSimboloDescubierto();
		}
		if (revelarTodo && esMina()) {
			return obtenerSimboloDescubierto();
		}
		if (marcada) {
			return 'M';
		}
		return '.';
	}

	private String formatearCoordenada() {
		return String.valueOf((char) ('A' + fila)) + (columna + 1);
	}

	public abstract boolean esMina();

	protected abstract char obtenerSimboloDescubierto();
}
