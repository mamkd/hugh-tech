package cl.duoc.hughtech.repository;

import cl.duoc.hughtech.dao.PersistenciaException;
import cl.duoc.hughtech.dao.TicketDAO;
import cl.duoc.hughtech.model.Ticket;

import java.sql.SQLException;
import java.util.List;

public class TicketRepository {

    public final TicketDAO dao;

    public TicketRepository(TicketDAO dao){
        this.dao = dao;

    }

    public List<Ticket> obtenerTodos() throws PersistenciaException{
        return dao.obtenerTodos();


    }

   public void insertar(Ticket ticket) throws PersistenciaException {
        dao.insertar(ticket);

   }

    public void actualizar(Ticket ticket) throws PersistenciaException{
        dao.actualizar(ticket);


    }

   public void eliminar(String numeroTicket) throws PersistenciaException{
        dao.eliminar(numeroTicket);




   }












}
