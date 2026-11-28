package buscaminas.persistencia;

import java.io.Serializable;

import buscaminas.excepciones.PersistenciaException;

public interface IGestorPersistencia<T extends Serializable> {

	void guardar(T estado, String rutaArchivo) throws PersistenciaException;

	T cargar(String rutaArchivo) throws PersistenciaException;
}
