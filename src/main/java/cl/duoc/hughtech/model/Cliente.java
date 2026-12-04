package cl.duoc.hughtech.model;

import java.util.Set;
import java.util.HashSet;

public class Cliente extends Persona {

    private Set<Ticket> ticketsGenerados;

    public Cliente(String run, String verificadorRun, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero, Set<Ticket> ticketsGenerados) {
        super(run, verificadorRun, primerNombre, segundoNombre, primerApellido, segundoApellido, genero);
        this.setTicketsGenerados(ticketsGenerados);
    }

    public Cliente(String run, String verificadorRun, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero) {
        super(run, verificadorRun, primerNombre, segundoNombre, primerApellido, segundoApellido, genero);
        this.ticketsGenerados = new HashSet<>();
    }

    public Set<Ticket> getTicketsGenerados() {
        return Set.copyOf(ticketsGenerados);
    }

    public void setTicketsGenerados(Set<Ticket> ticketsGenerados) throws IllegalArgumentException {
        if (ticketsGenerados == null) {
            throw new IllegalArgumentException("Tickets generados es null.");
        }
        this.ticketsGenerados = ticketsGenerados;
    }
}
