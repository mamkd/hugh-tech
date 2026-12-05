package cl.duoc.hughtech.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;
import java.util.HashMap;

public class TicketTender extends Ticket {

    private static final Map<String, Double> SISTEMAS_OPERATIVOS_PERMITIDOS = new HashMap<>(Map.of(
            "Linux", 2.0,
            "MacOS", 2.0,
            "Windows", 4.0
    ));

    private String sistemaOperativo;
    private String edicionProducto;
    private String versionProducto;
    private String fabricanteGPU;

    public TicketTender(String numeroTicket, LocalDate fechaCreacion, LocalTime horaCreacion, String descripcion, String prioridad, String estado, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable, String sistemaOperativo, String edicionProducto, String versionProducto, String fabricanteGPU) {
        super(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, estado, clienteOriginador, tecnicoCreador, tecnicoResponsable);
        this.setSistemaOperativo(sistemaOperativo);
        this.setEdicionProducto(edicionProducto);
        this.setVersionProducto(versionProducto);
        this.setFabricanteGPU(fabricanteGPU);
    }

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

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        if (TicketTender.validarTextoGenerico(sistemaOperativo, "Sistema operativo", 200)) {
            if (!SISTEMAS_OPERATIVOS_PERMITIDOS.containsKey(sistemaOperativo)) {
                throw new IllegalArgumentException("Sistema operativo no permitido: " + sistemaOperativo);
            }
        }
        this.sistemaOperativo = sistemaOperativo;
    }

    public String getEdicionProducto() {
        return edicionProducto;
    }

    public void setEdicionProducto(String edicionProducto) {
        if (TicketTender.validarTextoGenerico(edicionProducto, "Edición del producto", 200)) {
            this.edicionProducto = edicionProducto;
        }
    }

    public String getVersionProducto() {
        return versionProducto;
    }

    public void setVersionProducto(String versionProducto) {
        if (TicketTender.validarTextoGenerico(versionProducto, "Versión del producto", 50)) {
            this.versionProducto = versionProducto;
        }
    }

    public String getFabricanteGPU() {
        return fabricanteGPU;
    }

    public void setFabricanteGPU(String fabricanteGPU) {
        if (TicketTender.validarTextoGenerico(fabricanteGPU, "Nombre del fabricante de la GPU", 100)) {
            this.fabricanteGPU = fabricanteGPU;
        }
    }

    public double calcularTiempoResolucionEstimado() {
        return SISTEMAS_OPERATIVOS_PERMITIDOS.get(this.sistemaOperativo);
    }

}
