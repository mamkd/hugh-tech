/*
package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.dataBaseConnection.ConexionBD;
import cl.duoc.hughtech.model.*;
import com.mysql.cj.jdbc.exceptions.PacketTooBigException;
import com.mysql.cj.protocol.a.SqlDateValueEncoder;

import java.sql.*;
import java.sql.Date;
import java.util.*;


public class TicketDAOMySQL implements TicketDAO {

    private Cliente buscarCliente(Connection conexion, String run) throws SQLException {
        String sql = """
        SELECT * FROM persona;
        WHERE run
        """;

        try (PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, run);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return (Cliente) PersonaMapper.mapperCliente(rs, new HashSet<>(), new HashSet<>(), new HashSet<>(), new HashSet<>());


                } throw new SQLException("Error no se encontro cliente");



            }


        }




    }

    private Tecnico buscarTecnico(Connection conexion, int idTecnico) throws SQLException{
        String sql = """
         SELECT * FROM tecnico_especialidad
         WHERE id_tecnico
        
         """;
        try (PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1, idTecnico);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return (Tecnico) PersonaMapper.mapper(rs, new HashSet<>(), new HashSet<>(), new HashSet<>(), new HashSet<>());





                }

            } throw new SQLException("Error tecnico no encontrado");



        }

    }

    private void revertir(Connection conexion, SQLException errorRollBack){

        try {
            conexion.rollback();
            conexion.setAutoCommit(true);




        } catch (SQLException e){
            errorRollBack.addSuppressed(e);
        }



    }



    @Override
    public List<Ticket> obtenerTodos() throws PersistenciaException{
        List<Ticket> tickets = new ArrayList<>();
        String sql = """
        SELECT * FROM ticket
        """;

        try (Connection conexion = ConexionBD.getConnection()){
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()){

                String runCliente = rs.getString("run");
                int idTecnico = rs.getInt("id_tecnico");

                int idResponsable = rs.getInt("responsable");


                boolean noResponsable = rs.wasNull();

                Tecnico responsable = null;

                if (!noResponsable){
                    responsable = buscarTecnico(conexion, idResponsable);

                }



                Cliente cliente = buscarCliente(conexion, runCliente);

                Tecnico tecnico = buscarTecnico(conexion, idTecnico);

                Ticket ticket = Ticketmapper.mapper(rs, cliente, tecnico, responsable);

                tickets.add(ticket);

            }



        } catch (SQLException e){
            throw new PersistenciaException("Error: ", e);
        }
        return tickets;


    }

    @Override
    public void insertar(Ticket ticket) throws PersistenciaException{
        String sql = """
        INSERT INTO ticket(tipo, numero_ticket, fecha_creacion, hora_creacion,
        descripcion, prioridad, estado, cliente_originador, tecnico_creador,
        tecnico_responsable, version_antivirus, version_motor, version_virus_definition,
        fecha_ultima_actualizacion, proteccion_tiempo_real_activada, porcentaje_uso_cpu, uso_memoria,
        plan_cliente, categoria_problema, categoria_malware, nombre_producto,
        version_producto, codigo_error_sql, sistema_operativo, identificador_licencia,
        sistema_operativo, edicion_producto, version_producto, fabricante_gpu)
        VALUES(?,?,?,?,?,?,?,?,?,?,
               ?,?,?,?,?,?,?,?,?,?,
               ?,?,?,?,?,?,?,?,?)
        """;
        try (Connection conexion = ConexionBD.getConnection()) {
            try (PreparedStatement ps = conexion.prepareStatement(sql)){
                ps.setDate (2, Date.valueOf(ticket.getFechaCreacion()));
                ps.setTime(3, Time.valueOf(ticket.getHoraCreacion()));
                ps.setString(4, ticket.getDescripcion());
                ps.setString(5, ticket.getPrioridad());
                ps.setString(6, ticket.getEstado());
                ps.setString(7, ticket.getClienteOriginador().getRun());
                ps.setInt(8, ticket.getTecnicoCreador().getIdTecnico());
                ps.setInt(9, ticket.getTecnicoResponsable().getIdTecnico());


                if (ticket instanceof TicketAntivirus ticketAntivirus){
                    ps.setInt(1, 1);


                    ps.setString(10, ticketAntivirus.getVersionAntivirus());
                    ps.setString(11, ticketAntivirus.getVersionMotor());
                    ps.setString(12, ticketAntivirus.getVersionVirusDefinition());
                    ps.setDate(13, Date.valueOf(ticketAntivirus.getFechaUltimaActualizacion()));
                    ps.setBoolean(14, ticketAntivirus.isProteccionTiempoRealActivada());
                    ps.setDouble(15, ticketAntivirus.getPorcentajeUsoCPU());
                    ps.setDouble(16, ticketAntivirus.getUsoMemoria());;
                    ps.setString(17, ticketAntivirus.getPlanCliente());
                    ps.setString(18, ticketAntivirus.getCategoriaProblema());
                    ps.setString(19, ticketAntivirus.getCategoriaMalware());

                    ps.setNull(20, Types.VARCHAR);
                    ps.setNull(21, Types.VARCHAR);
                    ps.setNull(22, Types.VARCHAR);
                    ps.setNull(23, Types.VARCHAR);
                    ps.setNull(24, Types.VARCHAR);
                    ps.setNull(25, Types.VARCHAR);
                    ps.setNull(26, Types.VARCHAR);
                    ps.setNull(27, Types.VARCHAR);
                    ps.setNull(28, Types.VARCHAR);
                    ps.setNull(29, Types.VARCHAR);


                } else if (ticket instanceof TicketBD ticketBD){

                    ps.setInt(1, 2);


                    ps.setString(20, ticketBD.getNombreProducto());
                    ps.setString(21, ticketBD.getVersionProducto());
                    ps.setString(22, ticketBD.getCodigoErrorSQL());
                    ps.setString(23, ticketBD.getMensajeError());
                    ps.setString(24, ticketBD.getSistemaOperativo());
                    ps.setString(25, ((TicketBD) ticket).getIdentificadorLicencia());

                    ps.setNull(10, Types.VARCHAR);
                    ps.setNull(11, Types.VARCHAR);
                    ps.setNull(12, Types.VARCHAR);
                    ps.setNull(13, Types.DATE);
                    ps.setNull(14, Types.BOOLEAN);
                    ps.setNull(15, Types.DECIMAL);
                    ps.setNull(16, Types.DECIMAL);
                    ps.setNull(17, Types.VARCHAR);
                    ps.setNull(18, Types.VARCHAR);
                    ps.setNull(19, Types.VARCHAR);


                    ps.setNull(26, Types.VARCHAR);
                    ps.setNull(27, Types.VARCHAR);
                    ps.setNull(28, Types.VARCHAR);
                    ps.setNull(29, Types.VARCHAR);



                } else if (ticket instanceof TicketTender ticketTender){
                    ps.setInt(1, 3);

                    ps.setString(26, ticketTender.getSistemaOperativo());
                    ps.setString(27, ticketTender.getEdicionProducto());
                    ps.setString(28, ticketTender.getVersionProducto());
                    ps.setString(29, ticketTender.getFabricanteGPU());


                    ps.setNull(10, Types.VARCHAR);
                    ps.setNull(11, Types.VARCHAR);
                    ps.setNull(12, Types.VARCHAR);
                    ps.setNull(13, Types.DATE);
                    ps.setNull(14, Types.BOOLEAN);
                    ps.setNull(15, Types.DECIMAL);
                    ps.setNull(16, Types.DECIMAL);
                    ps.setNull(17, Types.VARCHAR);
                    ps.setNull(18, Types.VARCHAR);
                    ps.setNull(19, Types.VARCHAR);

                    ps.setNull(20, Types.VARCHAR);
                    ps.setNull(21, Types.VARCHAR);
                    ps.setNull(22, Types.VARCHAR);
                    ps.setNull(23, Types.VARCHAR);
                    ps.setNull(24, Types.VARCHAR);
                    ps.setNull(25, Types.VARCHAR);



                } else {
                    throw new PersistenciaException("Error tipo de ticket desconocido");
                }

                ps.executeUpdate();

                conexion.setAutoCommit(true);


            } catch (SQLException e){
                revertir(conexion, e);
                throw e;
            }




        } catch (SQLException e){
            throw new PersistenciaException("Error al insertar los datos", e);
        }



    }

    @Override
    public void actualizar(Ticket ticket) throws PersistenciaException{
        String sql = """
        UPDATE ticket
        SET tipo = ?,
            fecha_creacion = ?,
            hora_creacion = ?,
            descripcion = ?
            estado = ?,
            cliente_originador = ?,
            tecnico_creador = ?,
            tecnico_responsable = ?,
            version_antivirus = ?,
            version_motor = ?,
            version_virus_definition = ?,
            fecha_ultima_actualizacion = ?,
            proteccion_tiempo_real_activada = ?,
            porcentaje_uso_cpu = ?,
            uso_memoria = ?,
            plan_cliente = ?,
            categoria_problema = ?,
            categoria_malware = ?,
            nombre_producto = ?,
            version_producto = ?,
            codigo_error_sql = ?,
            mensaje_error_sql = ?,
            sistema_operativo = ?,
            identificador_licencia = ?,
            sistema_operativo = ?,
            edicion_producto = ?,
            version_producto = ?,
            fabricante_cpu = ?
            WHERE numero_ticket = ?,
            AND id_tecnico = ?,
            
            

        """;

        try (Connection conexion = ConexionBD.getConnection()){
            try (PreparedStatement ps = conexion.prepareStatement(sql)){
                conexion.setAutoCommit(false);
                ps.setDate (2, Date.valueOf(ticket.getFechaCreacion()));
                ps.setTime(3, Time.valueOf(ticket.getHoraCreacion()));
                ps.setString(4, ticket.getDescripcion());
                ps.setString(5, ticket.getPrioridad());
                ps.setString(6, ticket.getEstado());
                ps.setString(7, ticket.getClienteOriginador().getRun());
                ps.setInt(8, ticket.getTecnicoCreador().getIdTecnico());
                ps.setInt(9, ticket.getTecnicoResponsable().getIdTecnico());


                if (ticket instanceof TicketAntivirus ticketAntivirus){
                    ps.setString(10, ticketAntivirus.getVersionAntivirus());
                    ps.setString(11, ticketAntivirus.getVersionMotor());
                    ps.setString(12, ticketAntivirus.getVersionVirusDefinition());
                    ps.setDate(13, Date.valueOf(ticketAntivirus.getFechaUltimaActualizacion()));
                    ps.setBoolean(14, ticketAntivirus.isProteccionTiempoRealActivada());
                    ps.setDouble(15, ticketAntivirus.getPorcentajeUsoCPU());
                    ps.setDouble(16, ticketAntivirus.getUsoMemoria());;
                    ps.setString(17, ticketAntivirus.getPlanCliente());
                    ps.setString(18, ticketAntivirus.getCategoriaProblema());
                    ps.setString(19, ticketAntivirus.getCategoriaMalware());

                    ps.setNull(20, Types.VARCHAR);
                    ps.setNull(21, Types.VARCHAR);
                    ps.setNull(22, Types.VARCHAR);
                    ps.setNull(23, Types.VARCHAR);
                    ps.setNull(24, Types.VARCHAR);
                    ps.setNull(25, Types.VARCHAR);
                    ps.setNull(26, Types.VARCHAR);
                    ps.setNull(27, Types.VARCHAR);
                    ps.setNull(28, Types.VARCHAR);
                    ps.setNull(29, Types.VARCHAR);


                } else if (ticket instanceof TicketBD ticketBD){
                    ps.setNull(1, 2);


                    ps.setString(20, ticketBD.getNombreProducto());
                    ps.setString(21, ticketBD.getVersionProducto());
                    ps.setString(22, ticketBD.getCodigoErrorSQL());
                    ps.setString(23, ticketBD.getMensajeError());
                    ps.setString(24, ticketBD.getSistemaOperativo());
                    ps.setString(25, ((TicketBD) ticket).getIdentificadorLicencia());

                    ps.setNull(10, Types.VARCHAR);
                    ps.setNull(11, Types.VARCHAR);
                    ps.setNull(12, Types.VARCHAR);
                    ps.setNull(13, Types.DATE);
                    ps.setNull(14, Types.BOOLEAN);
                    ps.setNull(15, Types.DECIMAL);
                    ps.setNull(16, Types.DECIMAL);
                    ps.setNull(17, Types.VARCHAR);
                    ps.setNull(18, Types.VARCHAR);
                    ps.setNull(19, Types.VARCHAR);


                    ps.setNull(26, Types.VARCHAR);
                    ps.setNull(27, Types.VARCHAR);
                    ps.setNull(28, Types.VARCHAR);
                    ps.setNull(29, Types.VARCHAR);



                } else if (ticket instanceof TicketTender ticketTender) {
                    ps.setNull(1, 3);

                    ps.setString(26, ticketTender.getSistemaOperativo());
                    ps.setString(27, ticketTender.getEdicionProducto());
                    ps.setString(28, ticketTender.getVersionProducto());
                    ps.setString(29, ticketTender.getFabricanteGPU());


                    ps.setNull(10, Types.VARCHAR);
                    ps.setNull(11, Types.VARCHAR);
                    ps.setNull(12, Types.VARCHAR);
                    ps.setNull(13, Types.DATE);
                    ps.setNull(14, Types.BOOLEAN);
                    ps.setNull(15, Types.DECIMAL);
                    ps.setNull(16, Types.DECIMAL);
                    ps.setNull(17, Types.VARCHAR);
                    ps.setNull(18, Types.VARCHAR);
                    ps.setNull(19, Types.VARCHAR);

                    ps.setNull(20, Types.VARCHAR);
                    ps.setNull(21, Types.VARCHAR);
                    ps.setNull(22, Types.VARCHAR);
                    ps.setNull(23, Types.VARCHAR);
                    ps.setNull(24, Types.VARCHAR);
                    ps.setNull(25, Types.VARCHAR);

                } else {
                    throw new PersistenciaException("Error tipo de ticket desconocido");
                }

                if (ps.executeUpdate() == 0){
                    throw new PersistenciaException("Actualizacion invalida");
                }


                ps.setString(30, ticket.getNumeroTicket());
                ps.setInt(31, ticket.getTecnicoResponsable().getIdTecnico());

                conexion.setAutoCommit(true);
            } catch (SQLException e){
                revertir(conexion, e);
                throw e;
            }



        } catch (SQLException e){
            throw new PersistenciaException("Error al actualizar", e);
        }



    }

    @Override
    public void eliminar(String numeroTicket) throws PersistenciaException {
        String sql = """
        DELETE * FROM ticket
        WHERE numero_ticket
        
        """;
        try (Connection conexion = ConexionBD.getConnection();
        PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, numeroTicket);

            if (ps.executeUpdate() == 0){
                throw new PersistenciaException("eliminacion invalida");

            }

        } catch (SQLException e){
            throw new PersistenciaException("Error al realizar la eliminacion", e);
        }



    }
}
*/