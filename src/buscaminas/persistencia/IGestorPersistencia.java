package buscaminas.persistencia;

import java.io.Serializable;

import buscaminas.excepciones.PersistenciaException;

/**
 * Contrato para los gestores encargados de guardar y recuperar
 * el estado serializable de una partida.
 *
 * @param <T> tipo serializable que representa el estado del juego
 */
public interface IGestorPersistencia<T extends Serializable> {

	/**
	 * Guarda el estado especificado en la ruta indicada.
	 *
	 * @param estado      objeto serializable con el estado del juego
	 * @param rutaArchivo ruta del archivo destino
	 * @throws PersistenciaException si ocurre un error de entrada/salida o el estado es nulo
	 */
	void guardar(T estado, String rutaArchivo) throws PersistenciaException;

	/**
	 * Carga y reconstruye el estado guardado desde la ruta indicada.
	 *
	 * @param rutaArchivo ruta del archivo origen
	 * @return estado deserializado del juego
	 * @throws PersistenciaException si el archivo no existe, es invalido o falla la lectura
	 */
	T cargar(String rutaArchivo) throws PersistenciaException;
}
