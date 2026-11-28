package buscaminas.modelo;

public class CasillaSegura extends Casilla {

	private static final long serialVersionUID = 1L;

	private int minasAlrededor;

	public CasillaSegura(int fila, int columna) {
		super(fila, columna);
		this.minasAlrededor = 0;
	}

	public int getMinasAlrededor() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public void setMinasAlrededor(int minasAlrededor) {
		throw new UnsupportedOperationException("Pendiente de implementacion");
	}

	public void incrementarMinasAlrededor() {
		throw new UnsupportedOperationException("Pendiente de implementacion");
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
