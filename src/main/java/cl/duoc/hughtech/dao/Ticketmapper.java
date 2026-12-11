package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.model.*;
import javafx.scene.control.TableColumn;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class Ticketmapper {
    public static Ticket mapper(ResultSet rs, Cliente clienteOriginador, Tecnico tecnicoCreador, Tecnico tecnicoResponsable) throws SQLException {
        int tipo = rs.getInt("tipo");
        String numeroTicket = rs.getString("numero_ticket");
        LocalDate fechaCreacion = rs.getDate("fecha_creacion").toLocalDate();
        LocalTime horaCreacion = rs.getTime("hora_cracion").toLocalTime();
        String descripcion = rs.getString("descripcion");
        String prioridad = rs.getString("prioridad");
        String estado = rs.getString("estado");

        Ticket ticket;

        if (tipo == 1){
        String versionAntivirus = rs.getString("version_anti_virus");
        String versionMotor =  rs.getString("version_motor");
        String versionVirusDefinition = rs.getString("version_virus_definition");
        LocalDate fechaUltimaActualizacion = rs.getDate("fecha_ultima_actualizacion").toLocalDate();
        boolean proteccionTiempoRealActivada = rs.getBoolean("proteccion_tiempo_real_activada");
        double porcentajeUsoCPU = rs.getDouble("porcentaje_uso_cpu");
        double usoMemoria = rs.getDouble("uso_memoria");
        String planCliente = rs.getString("plan_cliente");
        String categoriaProblema = rs.getString("categoria_problema");
        String categoriaMalware = rs.getString("categoria_malware");

        ticket = new TicketAntivirus(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad,  clienteOriginador, tecnicoCreador, tecnicoResponsable, versionAntivirus, versionMotor, versionVirusDefinition, fechaUltimaActualizacion, proteccionTiempoRealActivada, porcentajeUsoCPU, usoMemoria, planCliente, categoriaProblema, categoriaMalware);

        } else if (tipo == 2){
          String nombreProducto = rs.getString("nombre_producto");
          String versionProducto = rs.getString("version_producto");
          String codigoErrorSQL =  rs.getString("codigo_error_sql");
          String mensajeError =  rs.getString("mensaje_error");
          String sistemaOperativo =  rs.getString("sistema_operativo");
          String identificadorLicencia =  rs.getString("identificador_licencia");

          ticket = new TicketBD(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad,  clienteOriginador, tecnicoCreador, tecnicoResponsable, nombreProducto, versionProducto, codigoErrorSQL, mensajeError, sistemaOperativo, identificadorLicencia);



        } else if (tipo == 3) {
            String sistemaOperativo = rs.getString("sistema_operativo");
            String edicionProducto = rs.getString("edicion_producto");
            String versionProducto = rs.getString("version_producto");
            String fabricanteCPU = rs.getString("fabricante_cpu");

            ticket = new TicketTender(numeroTicket, fechaCreacion, horaCreacion, descripcion, prioridad, clienteOriginador, tecnicoCreador, tecnicoResponsable, sistemaOperativo, edicionProducto, versionProducto, fabricanteCPU);

        } else {
            throw new SQLException("Error: " + tipo);
        }
        ticket.setEstado(estado);
        return ticket;

    }

}
