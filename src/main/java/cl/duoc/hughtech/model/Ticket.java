package cl.duoc.hughtech.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
import java.util.HashSet;

public abstract class Ticket {

    private static final Set<String> PRIORIDADES_PERMITIDAS = new HashSet<>(Set.of("ALTA", "MEDIA", "BAJA"));
    private static final Set<String> ESTADOS_PERMITIDOS = new HashSet<>(Set.of("ABIERTO", "EN PROCESO", "CERRADO"));
    private static final String REGEX_NUMERO_TICKET = "[A-Z]{2}-\\d{6}";

    protected String numeroTicket;
    protected LocalDate fechaCreacion;
    protected LocalTime horaCreacion;
    protected String descripcion;
    protected String prioridad;
    protected String estado;
    protected Cliente clienteOriginador;
    protected Tecnico tecnicoCreador;
    protected Tecnico tecnicoResponsable;



    public Ticket(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable) {
        this.setNumeroTicket(numeroTicket);
        this.setFechaCreacion(fechaCreacion);
        this.setHoraCreacion(horaCreacion);
        this.setDescripcion(descripcion);
        this.setPrioridad(prioridad);
        this.estado = "ABIERTO";
        this.setClienteOriginador(clienteOriginador);
        this.setTecnicoCreador(tecnicoCreador);
        this.setTecnicoResponsable(tecnicoResponsable);
    }

    public String getNumeroTicket() {
        return numeroTicket;
    }

    public void setNumeroTicket(String numeroTicket) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(numeroTicket, "Numero de ticket", 8)) {
            if (!numeroTicket.matches(REGEX_NUMERO_TICKET)) {
                throw new IllegalArgumentException("Número de ticket en formato incorrecto.");
            } else {
                this.numeroTicket = numeroTicket;
            }
        }
    };

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) throws IllegalArgumentException {
        if (fechaCreacion == null) {
            throw new IllegalArgumentException("Fecha es null.");
        }
        if (fechaCreacion.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fecha es posterior a la fecha actual (fecha ingresada: " + fechaCreacion + ", fecha actual: " + LocalDate.now() + ").");
        }
        this.fechaCreacion = fechaCreacion;
    }

    public LocalTime getHoraCreacion() {
        return horaCreacion;
    }

    public void setHoraCreacion(LocalTime horaCreacion) throws IllegalArgumentException {
        if (horaCreacion == null) {
            throw new IllegalArgumentException("Hora es null.");
        }
        this.horaCreacion = horaCreacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(descripcion, "Descripción", 5000)) {
            this.descripcion = descripcion;
        }
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) throws IllegalArgumentException {
        if (prioridad == null) {
            throw new IllegalArgumentException("Prioridad es null.");
        }
        if (!PRIORIDADES_PERMITIDAS.contains(prioridad)) {
            throw new IllegalArgumentException("Prioridad no permitida: " + prioridad + ".");
        }
        this.prioridad = prioridad;

    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) throws IllegalArgumentException {
        if (estado == null) {
            throw new IllegalArgumentException("Estado es es null.");
        }
        if  (!ESTADOS_PERMITIDOS.contains(estado)) {
            throw new IllegalArgumentException("Estado no permitida: " + estado + ".");
        }
        this.estado = estado;
    }

    public void procesar() throws CambioEstadoException {
        if (!this.getEstado().equals("ABIERTO")) {
            throw new CambioEstadoException("Se intentó pasar del estado " +  this.getEstado() + " a EN PROCESO.");
        }
        this.setEstado("EN PROCESO");
    }

    public abstract void cerrar() throws CambioEstadoException;

    public Cliente getClienteOriginador() {
        return clienteOriginador;
    }

    public void setClienteOriginador(Cliente clienteOriginador) throws IllegalArgumentException {
        if (clienteOriginador == null) {
            throw new IllegalArgumentException("Cliente originador es null.");
        }
        this.clienteOriginador = clienteOriginador;
    }

    public Tecnico getTecnicoCreador() {
        return tecnicoCreador;
    }

    public void setTecnicoCreador(Tecnico tecnicoCreador) throws IllegalArgumentException {
        if (tecnicoCreador == null) {
            throw new IllegalArgumentException("Técnico creador es null.");
        }
        this.tecnicoCreador = tecnicoCreador;
    }

    public Tecnico getTecnicoResponsable() {
        return tecnicoResponsable;
    }

    public void setTecnicoResponsable(Tecnico tecnicoResponsable) throws IllegalArgumentException {
        if (tecnicoResponsable == null) {
            throw new IllegalArgumentException("Tecnico responsable es null.");
        }
        this.tecnicoResponsable = tecnicoResponsable;
    }

    public abstract double calcularTiempoResolucionEstimado();
}
