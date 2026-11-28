package buscaminas.excepciones;

/**
 * Excepcion lanzada cuando el jugador intenta descubrir una casilla
 * que se encuentra actualmente marcada con una bandera.
 */
public class CasillaMarcadaException extends Exception {

	private static final long serialVersionUID = 1L;

	/**
	 * Crea la excepcion con un mensaje descriptivo.
	 *
	 * @param mensaje detalle del error ocurrido
	 */
	public CasillaMarcadaException(String mensaje) {
		super(mensaje);
	}

	/**
	 * Crea la excepcion con un mensaje descriptivo y la causa original.
	 *
	 * @param mensaje detalle del error ocurrido
	 * @param causa   excepcion original que provoco el fallo
	 */
	public CasillaMarcadaException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
