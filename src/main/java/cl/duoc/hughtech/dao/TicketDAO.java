package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.model.Ticket;

import java.sql.SQLException;
import java.util.List;

public interface TicketDAO {

    List<Ticket> obtenerTodos() throws PersistenciaException;

    void insertar(Ticket ticket) throws PersistenciaException;

    void actualizar(Ticket ticket) throws PersistenciaException;

    void eliminar(String numeroTicket) throws PersistenciaException;


}
