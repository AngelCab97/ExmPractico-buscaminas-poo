package buscaminas.persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import buscaminas.excepciones.PersistenciaException;
import buscaminas.modelo.EstadoPartida;

public class GestorArchivos implements IGestorPersistencia<EstadoPartida> {

	public static final String RUTA_POR_DEFECTO = "partidas/buscaminas.dat";

	@Override
	public void guardar(EstadoPartida estado, String rutaArchivo) throws PersistenciaException {
		if (estado == null) {
			throw new PersistenciaException("No se puede guardar un estado de partida nulo.");
		}
		validarRuta(rutaArchivo);

		Path ruta = Path.of(rutaArchivo);
		try {
			Path directorioPadre = ruta.getParent();
			if (directorioPadre != null) {
				Files.createDirectories(directorioPadre);
			}
			try (FileOutputStream archivoSalida = new FileOutputStream(ruta.toFile());
					ObjectOutputStream salida = new ObjectOutputStream(archivoSalida)) {
				salida.writeObject(estado);
			}
		} catch (IOException e) {
			throw new PersistenciaException("No se pudo guardar la partida en " + rutaArchivo + ".", e);
		}
	}

	@Override
	public EstadoPartida cargar(String rutaArchivo) throws PersistenciaException {
		validarRuta(rutaArchivo);

		File archivo = new File(rutaArchivo);
		if (!archivo.exists() || !archivo.isFile()) {
			throw new PersistenciaException("No existe ninguna partida guardada en " + rutaArchivo + ".");
		}

		try (FileInputStream archivoEntrada = new FileInputStream(archivo);
				ObjectInputStream entrada = new ObjectInputStream(archivoEntrada)) {
			Object objeto = entrada.readObject();
			if (objeto instanceof EstadoPartida estado) {
				return estado;
			}
			throw new PersistenciaException("El archivo no contiene una partida valida de Buscaminas.");
		} catch (IOException | ClassNotFoundException e) {
			throw new PersistenciaException("No se pudo cargar la partida desde " + rutaArchivo + ".", e);
		}
	}

	public boolean existePartidaGuardada(String rutaArchivo) {
		if (rutaArchivo == null || rutaArchivo.isBlank()) {
			return false;
		}
		return Files.isRegularFile(Path.of(rutaArchivo));
	}

	private void validarRuta(String rutaArchivo) throws PersistenciaException {
		if (rutaArchivo == null || rutaArchivo.isBlank()) {
			throw new PersistenciaException("La ruta del archivo no puede estar vacia.");
		}
	}
}
