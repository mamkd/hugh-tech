package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class Ticketmapper {

    private Ticketmapper() {
    }

    public static Ticket mapper(ResultSet rs, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable) throws SQLException {
        String tipoTicket = rs.getString("tipo_ticket");
        String numeroTicket = rs.getString("numero_ticket");
        LocalDate fechaCreacion = rs.getDate("fecha_creacion").toLocalDate();
        LocalTime horaCreacion = rs.getTime("hora_creacion").toLocalTime();
        String descripcion = rs.getString("descripcion");
        String prioridad = rs.getString("prioridad");
        String estado = rs.getString("estado");

        if (tipoTicket == null) {
            throw new SQLException("tipo_ticket es null");
        }

        Ticket ticket;

        if (tipoTicket.equals("ANTIVIRUS")) {
            String versionAntivirus = rs.getString("version_antivirus");
            String versionMotor = rs.getString("version_motor");
            String versionVirusDefinition = rs.getString("version_virus_definition");
            LocalDate fechaUltimaActualizacion = rs.getDate("fecha_ultima_actualizacion").toLocalDate();
            boolean proteccionTiempoReal = rs.getBoolean("proteccion_tiempo_real");
            double porcentajeUsoCPU = rs.getDouble("porcentaje_uso_cpu");
            double usoMemoria = rs.getDouble("uso_memoria");
            String planCliente = rs.getString("plan_cliente");
            String categoriaProblema = rs.getString("categoria_problema");
            String categoriaMalware = rs.getString("categoria_malware");

            ticket = new TicketAntivirus(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable, versionAntivirus, versionMotor, versionVirusDefinition, fechaUltimaActualizacion, proteccionTiempoReal, porcentajeUsoCPU, usoMemoria, planCliente, categoriaProblema, categoriaMalware);

        } else if (tipoTicket.equals("BD")) {
            String nombreProducto = rs.getString("nombre_producto");
            String versionProducto = rs.getString("bd_version_producto");
            String codigoErrorSQL = rs.getString("codigo_error_sql");
            String mensajeError = rs.getString("mensaje_error");
            String sistemaOperativo = rs.getString("bd_sistema_operativo");
            String identificadorLicencia = rs.getString("identificador_licencia");

            ticket = new TicketBD(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable, nombreProducto, versionProducto, codigoErrorSQL, mensajeError, sistemaOperativo, identificadorLicencia);


        } else if (tipoTicket.equals("TENDER")) {
            String sistemaOperativo = rs.getString("tender_sistema_operativo");
            String edicionProducto = rs.getString("edicion_producto");
            String versionProducto = rs.getString("tender_version_producto");
            String fabricanteGPU = rs.getString("fabricante_gpu");

            ticket = new TicketTender(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable, sistemaOperativo, edicionProducto, versionProducto, fabricanteGPU);

        } else {
            throw new SQLException("Tipo de ticket desconocido: " + tipoTicket);
        }

        ticket.setEstado(estado);
        return ticket;

    }


}
