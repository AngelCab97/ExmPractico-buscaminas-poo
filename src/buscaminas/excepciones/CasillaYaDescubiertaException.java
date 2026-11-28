package buscaminas.excepciones;

/**
 * Excepcion lanzada cuando el jugador intenta descubrir o marcar
 * una casilla que ya fue descubierta previamente.
 */
public class CasillaYaDescubiertaException extends Exception {

	private static final long serialVersionUID = 1L;

	/**
	 * Crea la excepcion con un mensaje descriptivo.
	 *
	 * @param mensaje detalle del error ocurrido
	 */
	public CasillaYaDescubiertaException(String mensaje) {
		super(mensaje);
	}

	/**
	 * Crea la excepcion con un mensaje descriptivo y la causa original.
	 *
	 * @param mensaje detalle del error ocurrido
	 * @param causa   excepcion original que provoco el fallo
	 */
	public CasillaYaDescubiertaException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
