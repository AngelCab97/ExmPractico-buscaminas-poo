package buscaminas.persistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.PersistenciaException;
import buscaminas.modelo.EstadoPartida;
import buscaminas.modelo.Jugador;
import buscaminas.modelo.Tablero;

class GestorArchivosTest {

	@TempDir
	Path directorioTemporal;

	@Test
	void debeGuardarYCargarEstadoCompletoDePartida()
			throws PersistenciaException, CasillaYaDescubiertaException, CasillaMarcadaException {
		boolean[][] mapa = new boolean[Tablero.FILAS][Tablero.COLUMNAS];
		mapa[0][2] = true;
		mapa[9][9] = true;

		Tablero tablero = new Tablero(mapa);
		tablero.descubrirCasilla(0, 0);
		tablero.alternarMarca(0, 2);

		Jugador jugador = new Jugador("Angel");
		jugador.incrementarMovimientos();

		EstadoPartida estadoOriginal = new EstadoPartida(jugador, tablero);
		Path archivo = directorioTemporal.resolve("guardado/partida.dat");

		GestorArchivos gestor = new GestorArchivos();
		assertFalse(gestor.existePartidaGuardada(archivo.toString()));

		gestor.guardar(estadoOriginal, archivo.toString());
		assertTrue(gestor.existePartidaGuardada(archivo.toString()));

		EstadoPartida estadoCargado = gestor.cargar(archivo.toString());
		assertEquals("Angel", estadoCargado.getJugador().getNombre());
		assertEquals(1, estadoCargado.getJugador().getMovimientos());
		assertTrue(estadoCargado.getTablero().getCasilla(0, 0).estaDescubierta());
		assertTrue(estadoCargado.getTablero().getCasilla(0, 2).estaMarcada());
		assertEquals(2, estadoCargado.getTablero().contarMinas());
	}

	@Test
	void debeLanzarExcepcionSiEstadoORutaSonInvalidosAlGuardar() {
		GestorArchivos gestor = new GestorArchivos();
		EstadoPartida estado = new EstadoPartida(new Jugador("Angel"), new Tablero());

		assertThrows(PersistenciaException.class, () -> gestor.guardar(null, "partida.dat"));
		assertThrows(PersistenciaException.class, () -> gestor.guardar(estado, ""));
		assertThrows(PersistenciaException.class, () -> gestor.guardar(estado, null));
	}

	@Test
	void debeLanzarExcepcionAlCargarArchivoInexistente() {
		GestorArchivos gestor = new GestorArchivos();
		Path inexistente = directorioTemporal.resolve("no_existe.dat");

		assertThrows(PersistenciaException.class, () -> gestor.cargar(inexistente.toString()));
	}

	@Test
	void debeLanzarExcepcionAlCargarArchivoCorrupto() throws IOException {
		Path archivoCorrupto = directorioTemporal.resolve("corrupto.dat");
		Files.writeString(archivoCorrupto, "contenido invalido");

		GestorArchivos gestor = new GestorArchivos();

		assertThrows(PersistenciaException.class, () -> gestor.cargar(archivoCorrupto.toString()));
	}
}
