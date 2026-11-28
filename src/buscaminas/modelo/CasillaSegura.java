package buscaminas.modelo;

public class CasillaSegura extends Casilla {

	private static final long serialVersionUID = 1L;

	private int minasAlrededor;

	public CasillaSegura(int fila, int columna) {
		super(fila, columna);
		this.minasAlrededor = 0;
	}

	public int getMinasAlrededor() {
		return minasAlrededor;
	}

	public void setMinasAlrededor(int minasAlrededor) {
		if (minasAlrededor < 0 || minasAlrededor > 8) {
			throw new IllegalArgumentException("Las minas adyacentes deben estar entre 0 y 8.");
		}
		this.minasAlrededor = minasAlrededor;
	}

	public void incrementarMinasAlrededor() {
		if (minasAlrededor < 8) {
			minasAlrededor++;
		}
	}

	@Override
	public boolean esMina() {
		return false;
	}

	@Override
	protected char obtenerSimboloDescubierto() {
		if (minasAlrededor == 0) {
			return 'V';
		}
		return (char) ('0' + minasAlrededor);
	}
}
