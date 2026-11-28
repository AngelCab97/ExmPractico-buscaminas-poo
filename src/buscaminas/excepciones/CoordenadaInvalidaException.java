package buscaminas.excepciones;

/**
 * Excepcion lanzada cuando una coordenada ingresada por el usuario
 * no tiene el formato esperado (por ejemplo, A5) o esta fuera del tablero.
 */
public class CoordenadaInvalidaException extends Exception {

	private static final long serialVersionUID = 1L;

	/**
	 * Crea la excepcion con un mensaje descriptivo.
	 *
	 * @param mensaje detalle del error ocurrido
	 */
	public CoordenadaInvalidaException(String mensaje) {
		super(mensaje);
	}

	/**
	 * Crea la excepcion con un mensaje descriptivo y la causa original.
	 *
	 * @param mensaje detalle del error ocurrido
	 * @param causa   excepcion original que provoco el fallo
	 */
	public CoordenadaInvalidaException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
