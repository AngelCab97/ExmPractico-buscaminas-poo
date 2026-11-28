package buscaminas.modelo;

/**
 * Define el comportamiento de un elemento del tablero que puede ser
 * marcado o desmarcado como sospechoso de contener una mina.
 */
public interface Marcable {

	/**
	 * Alterna el estado de marcado del elemento si aun no ha sido descubierto.
	 */
	void alternarMarca();

	/**
	 * Indica si el elemento se encuentra actualmente marcado.
	 *
	 * @return {@code true} si esta marcado; {@code false} en caso contrario
	 */
	boolean estaMarcada();
}
