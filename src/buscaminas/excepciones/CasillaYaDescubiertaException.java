package buscaminas.excepciones;

public class CasillaYaDescubiertaException extends Exception {

	private static final long serialVersionUID = 1L;

	public CasillaYaDescubiertaException(String mensaje) {
		super(mensaje);
	}

	public CasillaYaDescubiertaException(String mensaje, Throwable causa) {
		super(mensaje, causa);
	}
}
