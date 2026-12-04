package cl.duoc.hughtech.model;

import java.util.Set;
import java.util.HashSet;

public class Tecnico extends Persona {

    private static final Set<String> ESPECIALIDADES_PERMITIDAS = new HashSet<>(Set.of("BD", "AV", "3D"));

    private int idTecnico;
    private Set<String> especialidades;
    private Set<Ticket> ticketsCreados;
    private Set<Ticket> ticketsAsignados;

    public Tecnico(String run, String verificadorRun, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero, int idTecnico, Set<String> especialidades, Set<Ticket> ticketsCreados, Set<Ticket> ticketsAsignados) {
        super(run, verificadorRun, primerNombre, segundoNombre, primerApellido, segundoApellido, genero);
        this.setIdTecnico(idTecnico);
        this.setEspecialidades(especialidades);
        this.setTicketsCreados(ticketsCreados);
        this.setTicketsAsignados(ticketsAsignados);
    }

    public Tecnico(String run, String verificadorRun, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero, int idTecnico, Set<String> especialidades) {
        super(run, verificadorRun, primerNombre, segundoNombre, primerApellido, segundoApellido, genero);
        this.setIdTecnico(idTecnico);
        this.setEspecialidades(especialidades);
        this.ticketsCreados = new HashSet<>();
        this.ticketsAsignados = new HashSet<>();
    }

    public int getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(int idTecnico) throws IllegalArgumentException {
        if (idTecnico < 1) {
            throw new IllegalArgumentException("ID de técnico menor a 1.");
        }
        if (idTecnico > 999999) {
            throw new IllegalArgumentException("ID de técnico superior a 999999.");
        }
        this.idTecnico = idTecnico;
    }

    public Set<String> getEspecialidades() {
        return Set.copyOf(especialidades);
    }

    public void setEspecialidades(Set<String> especialidades) throws IllegalArgumentException {
        if (especialidades == null) {
            throw new IllegalArgumentException("Especialidades es null.");
        }
        for (String especialidad: especialidades) {
            if (!ESPECIALIDADES_PERMITIDAS.contains(especialidad)) {
                throw new IllegalArgumentException("Especialidades contiene especialidad no reconocida: " + especialidad);
            }
        }
        this.especialidades = especialidades;
    }

    public Set<Ticket> getTicketsCreados() {
        return Set.copyOf(ticketsCreados);
    }

    public void setTicketsCreados(Set<Ticket> ticketsCreados) throws IllegalArgumentException {
        if (ticketsCreados == null) {
            throw new IllegalArgumentException("Tickets creados es null.");
        }
        this.ticketsCreados = ticketsCreados;
    }

    public Set<Ticket> getTicketsAsignados() {
        return Set.copyOf(ticketsAsignados);
    }

    public void setTicketsAsignados(Set<Ticket> ticketsAsignados) throws IllegalArgumentException {
        if (ticketsAsignados == null) {
            throw new IllegalArgumentException("Tickets asignados es null.");
        }
        this.ticketsAsignados = ticketsAsignados;
    }
}
