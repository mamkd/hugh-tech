package cl.duoc.hughtech.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class TicketBD extends Ticket implements Reabrible {

    //public static final String REGEX_NUMERO_TICKET = "BD-\\d{6}";

    public static final int MAXIMO_PERMITIDO = 50;

    private String nombreProducto;
    private String versionProducto;
    private String codigoErrorSQL;
    private String mensajeError;
    private String sistemaOperativo;
    private String identificadorLicencia;

    public TicketBD(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String nombreProducto, String versionProducto, String codigoErrorSQL, String mensajeError, String sistemaOperativo, String identificadorLicencia) {
        super(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable);
        this.setNombreProducto(nombreProducto);
        this.setVersionProducto(versionProducto);
        this.setCodigoErrorSQL(codigoErrorSQL);
        this.setMensajeError(mensajeError);
        this.setSistemaOperativo(sistemaOperativo);
        this.setIdentificadorLicencia(identificadorLicencia);
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(nombreProducto, "Nombre del producto", 500)) {
            this.nombreProducto = nombreProducto;
        }
    }

    public String getVersionProducto() {
        return versionProducto;
    }

    public void setVersionProducto(String versionProducto) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(versionProducto, "Versión del producto", 50)) {
            this.versionProducto = versionProducto;
        }
    }

    public String getCodigoErrorSQL() {
        return codigoErrorSQL;
    }

    public void setCodigoErrorSQL(String codigoErrorSQL) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(codigoErrorSQL, "Código de error", 50)) {
            this.codigoErrorSQL = codigoErrorSQL;
        }
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public void setMensajeError(String mensajeError) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(mensajeError, "Mensaje de error", 5000)) {
            this.mensajeError = mensajeError;
        }
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(sistemaOperativo, "Nombre del sistema operativo", 100)) {
            this.sistemaOperativo = sistemaOperativo;
        }
    }

    public String getIdentificadorLicencia() {
        return identificadorLicencia;
    }

    public void setIdentificadorLicencia(String identificadorLicencia) throws IllegalArgumentException {
        if (UtilsValidacion.validarTextoGenerico(identificadorLicencia, "Identificador de licencia", 100)) {
            this.identificadorLicencia = identificadorLicencia;
        }
    }

    public double calcularTiempoResolucionEstimado() {
        return 10.0;
    }

    public void cerrar() throws CambioEstadoException {
        if (this.getEstado().equals("CERRADO")) {
            throw new CambioEstadoException("Se intentó cerrar un estado que ya está cerrado.");
        }
        this.setEstado("CERRADO");
    }

    public boolean isReabrible() {
        if (this.getEstado().equals("CERRADO")) {
            return true;
        } else {
            return false;
        }
    }

    public void reabrir(int cantidadActual) {
        if (this.isReabrible()) {
            if (cantidadActual < MAXIMO_PERMITIDO) {
                this.setEstado("ABIERTO");
            } else {
                throw new CuotaMaximaException("Cuota máxima alcanzada: " + MAXIMO_PERMITIDO);
            }
        }
    }

    public static TicketBD crearTicketBD(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String nombreProducto, String versionProducto, String codigoErrorSQL, String mensajeError, String sistemaOperativo, String identificadorLicencia, int cantidadActual) throws CuotaMaximaException {
        if (cantidadActual < MAXIMO_PERMITIDO) {
            return new TicketBD(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable, nombreProducto, versionProducto, codigoErrorSQL, mensajeError, sistemaOperativo, identificadorLicencia);
        } else {
            throw new CuotaMaximaException("Cuota máxima alcanzada: " + MAXIMO_PERMITIDO);
        }
    }

}
