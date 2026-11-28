package buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CoordenadaInvalidaException;

class TableroTest {

	@Test
	void tableroAleatorioDebeSerDe10Por10Con10Minas() {
		Tablero tablero = new Tablero();

		assertEquals(10, Tablero.FILAS);
		assertEquals(10, Tablero.COLUMNAS);
		assertEquals(10, tablero.contarMinas());
		assertEquals(90, tablero.contarCasillasSegurasRestantes());
		assertFalse(tablero.esJuegoTerminado());
		assertFalse(tablero.esVictoria());

		for (int f = 0; f < Tablero.FILAS; f++) {
			for (int c = 0; c < Tablero.COLUMNAS; c++) {
				assertNotNull(tablero.getCasilla(f, c));
			}
		}
	}

	@Test
	void debeCalcularMinasAdyacentesIncluyendoDiagonales() {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[0][0] = true;
		mapa[0][1] = true;
		mapa[1][0] = true;
		mapa[2][2] = true;

		Tablero tablero = new Tablero(mapa);

		CasillaSegura centro = (CasillaSegura) tablero.getCasilla(1, 1);
		CasillaSegura esquina = (CasillaSegura) tablero.getCasilla(9, 9);

		assertEquals(4, centro.getMinasAlrededor());
		assertEquals(0, esquina.getMinasAlrededor());
	}

	@Test
	void descubrirCasillaVaciaDebeRevelarEnCascadaHastaNumeros()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[0][3] = true;
		mapa[1][3] = true;
		mapa[2][3] = true;
		mapa[3][0] = true;
		mapa[3][1] = true;
		mapa[3][2] = true;
		mapa[3][3] = true;

		Tablero tablero = new Tablero(mapa);
		boolean pisoMina = tablero.descubrirCasilla(0, 0);

		assertFalse(pisoMina);
		assertTrue(tablero.getCasilla(0, 0).estaDescubierta());
		assertTrue(tablero.getCasilla(1, 1).estaDescubierta());
		assertTrue(tablero.getCasilla(2, 2).estaDescubierta());
		assertEquals('V', tablero.getCasilla(0, 0).obtenerSimbolo(false));
		assertEquals('3', tablero.getCasilla(2, 1).obtenerSimbolo(false));
		assertEquals('5', tablero.getCasilla(2, 2).obtenerSimbolo(false));
		assertFalse(tablero.getCasilla(0, 4).estaDescubierta());
	}

	@Test
	void descubrirMinaDebeTerminarJuegoConDerrota()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[4][4] = true;

		Tablero tablero = new Tablero(mapa);
		boolean pisoMina = tablero.descubrirCasilla(4, 4);

		assertTrue(pisoMina);
		assertTrue(tablero.esJuegoTerminado());
		assertFalse(tablero.esVictoria());
		assertTrue(tablero.getCasilla(4, 4).estaDescubierta());
	}

	@Test
	void descubrirTodasLasCasillasSegurasDebeDarVictoria()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[9][9] = true;

		Tablero tablero = new Tablero(mapa);
		tablero.descubrirCasilla(0, 0);

		assertTrue(tablero.esJuegoTerminado());
		assertTrue(tablero.esVictoria());
		assertEquals(0, tablero.contarCasillasSegurasRestantes());
	}

	@Test
	void debeLanzarExcepcionAlDescubrirCasillaYaDescubierta()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[0][1] = true;

		Tablero tablero = new Tablero(mapa);
		tablero.descubrirCasilla(0, 0);

		assertThrows(CasillaYaDescubiertaException.class, () -> tablero.descubrirCasilla(0, 0));
	}

	@Test
	void debePermitirMarcarYDesmarcarCasillasCubiertas() throws CasillaYaDescubiertaException {
		Tablero tablero = new Tablero();

		tablero.alternarMarca(2, 5);
		assertTrue(tablero.getCasilla(2, 5).estaMarcada());
		assertEquals(1, tablero.contarMarcadas());

		tablero.alternarMarca(2, 5);
		assertFalse(tablero.getCasilla(2, 5).estaMarcada());
		assertEquals(0, tablero.contarMarcadas());
	}

	@Test
	void debeLanzarExcepcionAlMarcarCasillaYaDescubierta()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[0][1] = true;

		Tablero tablero = new Tablero(mapa);
		tablero.descubrirCasilla(0, 0);

		assertThrows(CasillaYaDescubiertaException.class, () -> tablero.alternarMarca(0, 0));
	}

	@Test
	void debeLanzarArrayIndexOutOfBoundsEnIndicesFueraDeRango() {
		Tablero tablero = new Tablero();

		assertThrows(ArrayIndexOutOfBoundsException.class, () -> tablero.getCasilla(10, 0));
		assertThrows(ArrayIndexOutOfBoundsException.class, () -> tablero.getCasilla(-1, 5));
	}

	@Test
	void debeParsearCoordenadasValidasYRechazarInvalidas() throws CoordenadaInvalidaException {
		assertArrayEquals(new int[] { 0, 4 }, Tablero.parsearCoordenada("A5"));
		assertArrayEquals(new int[] { 9, 9 }, Tablero.parsearCoordenada("j10"));
		assertArrayEquals(new int[] { 2, 0 }, Tablero.parsearCoordenada(" C1 "));

		assertThrows(CoordenadaInvalidaException.class, () -> Tablero.parsearCoordenada(""));
		assertThrows(CoordenadaInvalidaException.class, () -> Tablero.parsearCoordenada("K5"));
		assertThrows(CoordenadaInvalidaException.class, () -> Tablero.parsearCoordenada("A11"));
		assertThrows(CoordenadaInvalidaException.class, () -> Tablero.parsearCoordenada("A0"));
		assertThrows(CoordenadaInvalidaException.class, () -> Tablero.parsearCoordenada("5A"));
	}
}
