package buscaminas.excepciones;

/**
 * Excepcion lanzada cuando ocurre un error al guardar o cargar
 * el estado persistido de una partida.
 */
public class PersistenciaException extends Exception {

	private static final long serialVersionUID = 1L;

	/**
	 * Crea la excepcion con un mensaje descriptivo.
	 *
	 * @param mensaje detalle del error ocurrido
	 */
	public PersistenciaException(String mensaje) {
		super(mensaje);
	}

	/**
	 * Crea la excepcion con un mensaje descriptivo y la causa original.
	 *
	 * @param mensaje detalle del error ocurrido
	 * @param causa   excepcion original que provoco el fallo
	 */
	public PersistenciaException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
