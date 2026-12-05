package cl.duoc.hughtech.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class TicketBD extends Ticket implements Reabrible {

    public static final String REGEX_NUMERO_TICKET = "BD-\\d{6}";

    private String nombreProducto;
    private String versionProducto;
    private String codigoErrorSQL;
    private String mensajeError;
    private String sistemaOperativo;
    private String identificadorLicencia;

    public TicketBD(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, String estado, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String nombreProducto, String versionProducto, String codigoErrorSQL, String mensajeError, String sistemaOperativo, String identificadorLicencia) {
        super(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, estado, clienteOriginador, tecnicoCreador, tecnicoResponsable);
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
        if  (nombreProducto == null) {
            throw new IllegalArgumentException("Nombre de producto es null.");
        }
        if (nombreProducto.isBlank()) {
            throw new IllegalArgumentException("Nombre de producto está en blanco.");
        }
        if (nombreProducto.length() > 500) {
            throw new IllegalArgumentException("Nombre del producto excede los 500 carácteres.");
        }
        this.nombreProducto = nombreProducto;
    }

    public String getVersionProducto() {
        return versionProducto;
    }

    public void setVersionProducto(String versionProducto) throws IllegalArgumentException {
        if (versionProducto == null) {
            throw new IllegalArgumentException("Version del producto es null.");
        }
        if (versionProducto.isBlank()) {
            throw new IllegalArgumentException("Versión del producto está en blanco.");
        }
        if (versionProducto.length() > 50) {
            throw new IllegalArgumentException("Versión del producto excede los 50 carácteres.");
        }
        this.versionProducto = versionProducto;
    }

    public String getCodigoErrorSQL() {
        return codigoErrorSQL;
    }

    public void setCodigoErrorSQL(String codigoErrorSQL) throws IllegalArgumentException {
        if (codigoErrorSQL == null) {
            throw new IllegalArgumentException("Código de error SQL es null.");
        }
        if (codigoErrorSQL.isBlank()) {
            throw new IllegalArgumentException("Código de error está en blanco.");
        }
        if (codigoErrorSQL.length() > 50) {
            throw new IllegalArgumentException("Código de error excede los 50 carácteres.");
        }
        this.codigoErrorSQL = codigoErrorSQL;
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public void setMensajeError(String mensajeError) throws IllegalArgumentException {
        if (mensajeError == null) {
            throw new IllegalArgumentException("Mensaje de error es null.");
        }
        if (mensajeError.isBlank()) {
            throw new IllegalArgumentException("Mensaje de error está en blanco.");
        }
        if (mensajeError.length() > 5000) {
            throw new IllegalArgumentException("Mensaje de error excede los 5000 carácteres.");
        }
        this.mensajeError = mensajeError;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) throws IllegalArgumentException {
        if (sistemaOperativo == null) {
            throw new IllegalArgumentException("Sistema operativo es null.");
        }
        if (sistemaOperativo.isBlank()) {
            throw new IllegalArgumentException("Sistema operativo está en blanco..");
        }
        if (sistemaOperativo.length() > 100) {
            throw new IllegalArgumentException("Nombre del sistema operativo excede los 100 carácteres.");
        }
        this.sistemaOperativo = sistemaOperativo;
    }

    public String getIdentificadorLicencia() {
        return identificadorLicencia;
    }

    public void setIdentificadorLicencia(String identificadorLicencia) throws IllegalArgumentException {
        if (identificadorLicencia == null) {
            throw new IllegalArgumentException("Identificador de licencia es null.");
        }
        if (identificadorLicencia.isBlank()) {
            throw new IllegalArgumentException("Identificador de licencia está en blanco.");
        }
        if (identificadorLicencia.length() > 100) {
            throw new IllegalArgumentException("Identificador de licencia excede los 100 carácteres.");
        }
        this.identificadorLicencia = identificadorLicencia;
    }

    public double calcularTiempoResolucionEstimado() {
        return 10.0;
    }

    public boolean isReabrible() {
        if (this.getEstado().equals("CERRADO")) {
            return true;
        } else {
            return false;
        }
    }

    public void reabrir() {
        if (this.isReabrible()) {
            this.estado = "ABIERTO";
        }
    }

}
