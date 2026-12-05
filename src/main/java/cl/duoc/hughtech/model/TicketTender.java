package cl.duoc.hughtech.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;
import java.util.HashMap;

public class TicketTender extends Ticket {

    private static final Map<String, Double> TIEMPOS_SISTEMA_OPERATIVO = new HashMap<>(Map.of(
            "Linux", 2.0,
            "MacOS", 2.0,
            "Windows", 4.0
    ));

    public static final int MAXIMO_PERMITIDO = 10;
    public static int cantidadActual = 0;


    private String sistemaOperativo;
    private String edicionProducto;
    private String versionProducto;
    private String fabricanteGPU;

    public TicketTender(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String sistemaOperativo, String edicionProducto, String versionProducto, String fabricanteGPU) {
        super(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable);
        this.setSistemaOperativo(sistemaOperativo);
        this.setEdicionProducto(edicionProducto);
        this.setVersionProducto(versionProducto);
        this.setFabricanteGPU(fabricanteGPU);
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        if (UtilsValidacion.validarTextoGenerico(sistemaOperativo, "Sistema operativo", 200)) {
            if (!TIEMPOS_SISTEMA_OPERATIVO.containsKey(sistemaOperativo)) {
                throw new IllegalArgumentException("Sistema operativo no permitido: " + sistemaOperativo);
            }
        }
        this.sistemaOperativo = sistemaOperativo;
    }

    public String getEdicionProducto() {
        return edicionProducto;
    }

    public void setEdicionProducto(String edicionProducto) {
        if (UtilsValidacion.validarTextoGenerico(edicionProducto, "Edición del producto", 200)) {
            this.edicionProducto = edicionProducto;
        }
    }

    public String getVersionProducto() {
        return versionProducto;
    }

    public void setVersionProducto(String versionProducto) {
        if (UtilsValidacion.validarTextoGenerico(versionProducto, "Versión del producto", 50)) {
            this.versionProducto = versionProducto;
        }
    }

    public String getFabricanteGPU() {
        return fabricanteGPU;
    }

    public void setFabricanteGPU(String fabricanteGPU) {
        if (UtilsValidacion.validarTextoGenerico(fabricanteGPU, "Nombre del fabricante de la GPU", 100)) {
            this.fabricanteGPU = fabricanteGPU;
        }
    }

    public void cerrar() throws CambioEstadoException {
        if (this.getEstado().equals("CERRADO")) {
            throw new CambioEstadoException("Se intentó cerrar un estado que ya está cerrado.");
        }
        cantidadActual--;
        this.setEstado("CERRADO");
    }

    public double calcularTiempoResolucionEstimado() {
        return TIEMPOS_SISTEMA_OPERATIVO.get(this.sistemaOperativo);
    }

    public static TicketTender crearTicketTender(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String sistemaOperativo, String edicionProducto, String versionProducto, String fabricanteGPU) throws CuotaMaximaException {
        if (cantidadActual < MAXIMO_PERMITIDO) {
            cantidadActual++;
            return new TicketTender(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable, sistemaOperativo, edicionProducto, versionProducto, fabricanteGPU);
        } else {
            throw new CuotaMaximaException("Cuota máxima alcanzada: " + MAXIMO_PERMITIDO);
        }
    }

}
