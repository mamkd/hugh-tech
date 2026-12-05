package cl.duoc.hughtech.model;

import java.time.LocalTime;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDate;

public class TicketAntivirus extends Ticket implements Reabrible {

    private static final Map<String, Double> FACTOR_CATEGORIA = new HashMap<>(Map.of(
            "MALWARE", 4.0,
            "INSTALACION", 1.0,
            "ACTUALIZACION", 2.0,
            "LICENCIA", 2.0,
            "PERFORMANCE", 2.5
    ));

    private static final Map<String, Double> FACTOR_MALWARE = new HashMap<>(Map.of(
            "VIRUS", 2.0,
            "TROYANO", 2.0,
            "PHISHING", 4.0,
            "SPYWARE", 4.0,
            "RANSOMWARE", 4.0
    ));

    private String versionAntivirus;
    private String versionMotor;
    private String versionVirusDefinition;
    private LocalDate fechaUltimaActualizacion;
    private boolean proteccionTiempoRealActivada;
    private double porcentajeUsoCPU;
    private double usoMemoria;
    private String planCliente;
    private String categoriaProblema;
    private String categoriaMalware;

    public static boolean validarTextoGenerico(String textoPorValidar, String nombreValor, int longitudMaxima) throws IllegalArgumentException {
        if (textoPorValidar == null) {
            throw new IllegalArgumentException(nombreValor + "es null.");
        }
        if (textoPorValidar.isBlank()) {
            throw new IllegalArgumentException(nombreValor + "está en blanco.");
        }
        if (textoPorValidar.length() > longitudMaxima) {
            throw new IllegalArgumentException(nombreValor + "excede los " + longitudMaxima + " carácteres.");
        }
        return true;
    }

    public TicketAntivirus(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, String estado, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String versionAntivirus, String versionMotor, String versionVirusDefinition, LocalDate fechaUltimaActualizacion, boolean proteccionTiempoRealActivada, double porcentajeUsoCPU, double usoMemoria, String planCliente, String categoriaProblema, String categoriaMalware) {
        super(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, estado, clienteOriginador, tecnicoCreador, tecnicoResponsable);
        this.setVersionAntivirus(versionAntivirus);
        this.setVersionMotor(versionMotor);
        this.setVersionVirusDefinition(versionVirusDefinition);
        this.setFechaUltimaActualizacion(fechaUltimaActualizacion);
        this.setProteccionTiempoRealActivada(proteccionTiempoRealActivada);
        this.setPorcentajeUsoCPU(porcentajeUsoCPU);
        this.setUsoMemoria(usoMemoria);
        this.setPlanCliente(planCliente);
        this.setCategoriaProblema(categoriaProblema);
        this.setCategoriaMalware(categoriaMalware);
    }

    public String getVersionAntivirus() {
        return versionAntivirus;
    }

    public void setVersionAntivirus(String versionAntivirus) throws IllegalArgumentException {
        if (TicketAntivirus.validarTextoGenerico(versionAntivirus, "Versión antivirus", 50)) {
            this.versionAntivirus = versionAntivirus;
        }
    }

    public String getVersionMotor() {
        return versionMotor;
    }

    public void setVersionMotor(String versionMotor) throws IllegalArgumentException {
        if (TicketAntivirus.validarTextoGenerico(versionMotor, "Versión del motor del antivirus", 50)) {
            this.versionMotor = versionMotor;
        }
    }

    public String getVersionVirusDefinition() {
        return versionVirusDefinition;
    }

    public void setVersionVirusDefinition(String versionVirusDefinition) throws IllegalArgumentException {
        if (TicketAntivirus.validarTextoGenerico(versionVirusDefinition, "Versión de definición de virus", 50)) {
            this.versionVirusDefinition = versionVirusDefinition;
        }
    }

    public LocalDate getFechaUltimaActualizacion() {
        return fechaUltimaActualizacion;
    }

    public void setFechaUltimaActualizacion(LocalDate fechaUltimaActualizacion) throws IllegalArgumentException {
        if (fechaUltimaActualizacion == null) {
            throw new IllegalArgumentException("Fecha de la última actualización es null.");
        }
        if (fechaUltimaActualizacion.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fecha de la última actualización es posterior a la fecha actual.");
        }
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
    }

    public boolean isProteccionTiempoRealActivada() {
        return proteccionTiempoRealActivada;
    }

    public void setProteccionTiempoRealActivada(boolean proteccionTiempoRealActivada) throws IllegalArgumentException {
        this.proteccionTiempoRealActivada = proteccionTiempoRealActivada;
    }

    public double getPorcentajeUsoCPU() {
        return porcentajeUsoCPU;
    }

    public void setPorcentajeUsoCPU(double porcentajeUsoCPU) throws IllegalArgumentException {
        if (porcentajeUsoCPU < 0.0) {
            throw new IllegalArgumentException("Porcentaje de uso de CPU negativo.");
        }
        if (porcentajeUsoCPU > 1.0) {
            throw new IllegalArgumentException("Porcentaje de uso de CPU mayor al 100%.");
        }
        this.porcentajeUsoCPU = porcentajeUsoCPU;
    }

    public double getUsoMemoria() {
        return usoMemoria;
    }

    public void setUsoMemoria(double usoMemoria) throws IllegalArgumentException {
        if (usoMemoria < 0.0) {
            throw new IllegalArgumentException("Uso de memoria negativo.");
        }
        this.usoMemoria = usoMemoria;
    }

    public String getPlanCliente() {
        return planCliente;
    }

    public void setPlanCliente(String planCliente) throws IllegalArgumentException {
        if (TicketAntivirus.validarTextoGenerico(planCliente, "Nombre del plan del cliente", 200)) {
            this.planCliente = planCliente;
        }
    }

    public String getCategoriaProblema() {
        return categoriaProblema;
    }

    public void setCategoriaProblema(String categoriaProblema) throws IllegalArgumentException {
        if (TicketAntivirus.validarTextoGenerico(categoriaProblema, "Categoría del problema", 50)) {
            if (!FACTOR_CATEGORIA.containsKey(categoriaProblema)) {
                throw new IllegalArgumentException("Categoría de problema no válida.");
            }
        }
        this.categoriaProblema = categoriaProblema;
    }

    public String getCategoriaMalware() {
        return categoriaMalware;
    }

    public void setCategoriaMalware(String categoriaMalware) throws IllegalArgumentException {
        if (TicketAntivirus.validarTextoGenerico(categoriaMalware, "Categoría del problema", 50)) {
            if (!this.categoriaMalware.equals("MALWARE")) {
                throw new IllegalArgumentException("No puede asignarse una categoría de malware si la categoría de problema no es MALWARE.");
            }
            if (!FACTOR_MALWARE.containsKey(categoriaMalware)) {
                throw new IllegalArgumentException("Categoría de malware no válida.");
            }
        }
        this.categoriaMalware = categoriaMalware;
    }

    public double calcularTiempoResolucionEstimado() {
        double exponente = FACTOR_CATEGORIA.get(this.categoriaProblema) * ((this.categoriaMalware == null) ? 1.0 : FACTOR_MALWARE.get(this.categoriaMalware));
        return Math.ceil(1.5 * Math.pow(2.0, exponente));
    }

    public boolean isReabrible() {
        if (this.getCategoriaProblema().equals("MALWARE") && this.getEstado().equals("CERRADO")) {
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
