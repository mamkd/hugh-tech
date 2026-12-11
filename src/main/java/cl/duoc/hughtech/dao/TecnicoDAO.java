package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.model.Tecnico;

import java.util.List;

public interface TecnicoDAO {

    List<Tecnico> obtenerTodos() throws PersistenciaException;

    void insertar(Tecnico tecnico) throws PersistenciaException;

    void actualizar(Tecnico tecnico) throws PersistenciaException;

    void eliminar(int idTecnico) throws PersistenciaException;

    Tecnico buscarPorRun(String runTecnico) throws PersistenciaException;

    Tecnico buscarPorId(int idTecnico) throws PersistenciaException;

}
