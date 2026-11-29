package buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class JugadorTest {

	@Test
	void jugadorDebeInicializarseConNombreRecortadoYCeroMovimientos() {
		Jugador jugador = new Jugador("  Angel  ");

		assertEquals("Angel", jugador.getNombre());
		assertEquals(0, jugador.getMovimientos());
	}

	@Test
	void jugadorDebeRechazarNombreNuloOVacio() {
		assertThrows(IllegalArgumentException.class, () -> new Jugador(null));
		assertThrows(IllegalArgumentException.class, () -> new Jugador("   "));
	}

	@Test
	void jugadorDebeContarYReiniciarMovimientos() {
		Jugador jugador = new Jugador("Angel");

		jugador.incrementarMovimientos();
		jugador.incrementarMovimientos();
		assertEquals(2, jugador.getMovimientos());

		jugador.reiniciarMovimientos();
		assertEquals(0, jugador.getMovimientos());
	}

	@Test
	void jugadorDebeActualizarNombreValidoYRechazarInvalido() {
		Jugador jugador = new Jugador("Angel");
		jugador.setNombre("Carlos");

		assertEquals("Carlos", jugador.getNombre());
		assertThrows(IllegalArgumentException.class, () -> jugador.setNombre(""));
	}
}
