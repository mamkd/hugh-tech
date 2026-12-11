package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.model.Cliente;

import java.util.List;

public interface ClienteDAO {

    List<Cliente> obtenerTodos() throws PersistenciaException;

    void insertar(Cliente cliente) throws PersistenciaException;

    void actualizar(Cliente cliente) throws PersistenciaException;

    void eliminar(String runCliente) throws PersistenciaException;

    Cliente buscarPorRun(String runCliente) throws PersistenciaException;

}
