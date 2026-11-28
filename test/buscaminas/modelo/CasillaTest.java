package buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;

class CasillaTest {

	@Test
	void casillaInicialDebeEstarCubiertaYSinMarca() {
		Casilla segura = new CasillaSegura(2, 3);

		assertEquals(2, segura.getFila());
		assertEquals(3, segura.getColumna());
		assertFalse(segura.estaDescubierta());
		assertFalse(segura.estaMarcada());
		assertEquals('.', segura.obtenerSimbolo(false));
	}

	@Test
	void casillaMinaDebeReportarEsMinaYSimboloXAlDescubrir()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		Casilla mina = new CasillaMina(0, 0);

		assertTrue(mina.esMina());
		assertEquals('.', mina.obtenerSimbolo(false));
		assertEquals('X', mina.obtenerSimbolo(true));

		mina.descubrir();
		assertTrue(mina.estaDescubierta());
		assertEquals('X', mina.obtenerSimbolo(false));
	}

	@Test
	void casillaSeguraSinMinasAdyacentesDebeMostrarVAlDescubrir()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		CasillaSegura segura = new CasillaSegura(1, 1);

		assertFalse(segura.esMina());
		assertEquals(0, segura.getMinasAlrededor());

		segura.descubrir();
		assertEquals('V', segura.obtenerSimbolo(false));
	}

	@Test
	void casillaSeguraConMinasAdyacentesDebeMostrarNumeroAlDescubrir()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		CasillaSegura segura = new CasillaSegura(4, 4);
		segura.incrementarMinasAlrededor();
		segura.incrementarMinasAlrededor();
		segura.incrementarMinasAlrededor();

		assertEquals(3, segura.getMinasAlrededor());

		segura.descubrir();
		assertEquals('3', segura.obtenerSimbolo(false));
	}

	@Test
	void alternarMarcaDebeCambiarEstadoYSimboloCuandoEstaCubierta() {
		Casilla segura = new CasillaSegura(0, 1);

		segura.alternarMarca();
		assertTrue(segura.estaMarcada());
		assertEquals('M', segura.obtenerSimbolo(false));

		segura.alternarMarca();
		assertFalse(segura.estaMarcada());
		assertEquals('.', segura.obtenerSimbolo(false));
	}

	@Test
	void noDebePermitirDescubrirCasillaMarcada() {
		Casilla segura = new CasillaSegura(0, 0);
		segura.alternarMarca();

		assertThrows(CasillaMarcadaException.class, segura::descubrir);
		assertFalse(segura.estaDescubierta());
	}

	@Test
	void noDebePermitirDescubrirCasillaYaDescubierta()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		Casilla segura = new CasillaSegura(5, 5);
		segura.descubrir();

		assertThrows(CasillaYaDescubiertaException.class, segura::descubrir);
	}

	@Test
	void noDebePermitirMarcarCasillaYaDescubierta()
			throws CasillaYaDescubiertaException, CasillaMarcadaException {
		Casilla segura = new CasillaSegura(5, 5);
		segura.descubrir();
		segura.alternarMarca();

		assertFalse(segura.estaMarcada());
	}
}
