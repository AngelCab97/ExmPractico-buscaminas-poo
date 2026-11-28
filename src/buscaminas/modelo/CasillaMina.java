package buscaminas.modelo;

public class CasillaMina extends Casilla {

	private static final long serialVersionUID = 1L;

	public CasillaMina(int fila, int columna) {
		super(fila, columna);
	}

	@Override
	public boolean esMina() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	@Override
	protected char obtenerSimboloDescubierto() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}
}
