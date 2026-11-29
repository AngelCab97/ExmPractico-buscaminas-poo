package buscaminas.controlador;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Path;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import buscaminas.persistencia.GestorArchivos;
import buscaminas.vista.VistaConsola;

class ControladorJuegoTest {

	@TempDir
	Path directorioTemporal;

	@Test
	void debeManejarInputMismatchEnMenuPrincipalYSalirCorrectamente() {
		String entradaSimulada = String.join(System.lineSeparator(),
				"abc",
				"9",
				"3") + System.lineSeparator();

		ByteArrayOutputStream bufferSalida = new ByteArrayOutputStream();
		VistaConsola vista = new VistaConsola(new Scanner(entradaSimulada), new PrintStream(bufferSalida));
		ControladorJuego controlador = new ControladorJuego(
				vista,
				new GestorArchivos(),
				directorioTemporal.resolve("partida.dat").toString());

		controlador.iniciar();

		String salida = bufferSalida.toString();
		assertTrue(salida.contains("Debes ingresar un numero valido."));
		assertTrue(salida.contains("Opcion fuera de rango."));
		assertTrue(salida.contains("Gracias por jugar Buscaminas."));
	}

	@Test
	void debeIniciarPartidaMarcarGuardarYCargarSinErrores() {
		Path archivo = directorioTemporal.resolve("guardada.dat");
		String entradaSimulada = String.join(System.lineSeparator(),
				"1",
				"",
				"Angel",
				"2",
				"Z99",
				"2",
				"A5",
				"3",
				"4",
				"2",
				"4",
				"3") + System.lineSeparator();

		ByteArrayOutputStream bufferSalida = new ByteArrayOutputStream();
		VistaConsola vista = new VistaConsola(new Scanner(entradaSimulada), new PrintStream(bufferSalida));
		ControladorJuego controlador = new ControladorJuego(
				vista,
				new GestorArchivos(),
				archivo.toString());

		controlador.iniciar();

		String salida = bufferSalida.toString();
		assertTrue(salida.contains("El nombre del jugador no puede estar vacio."));
		assertTrue(salida.contains("Fila fuera de rango."));
		assertTrue(salida.contains("Casilla marcada con bandera [M]."));
		assertTrue(salida.contains("Partida guardada correctamente"));
		assertTrue(salida.contains("Continuando juego de Angel."));
	}
}
