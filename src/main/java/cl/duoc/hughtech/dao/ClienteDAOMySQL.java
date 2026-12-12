package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.dataBaseConnection.ConexionBD;
import cl.duoc.hughtech.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOMySQL implements ClienteDAO {

    private static final String SQL_OBTENER_TODOS = """
SELECT p.run_persona, p.verificador, p.primer_nombre, p.segundo_nombre, p.primer_apellido, p.segundo_apellido, p.genero 
FROM persona as p
INNER JOIN cliente c ON p.run_persona = c.run_cliente;
""";

    private static final String SQL_VERIFICAR_PERSONA = "SELECT run_persona FROM persona WHERE run_persona = ?";

    private static final String SQL_INSERTAR_PERSONA = "INSERT INTO persona VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_INSERTAR_CLIENTE = "INSERT INTO cliente VALUES (?)";

    private static final String SQL_ACTUALIZAR = """
UPDATE persona
SET verificador = ?, primer_nombre = ?, segundo_nombre = ?, primer_apellido = ?, segundo_apellido = ?, genero = ?
WHERE run_persona = ?
""";
    private static final String SQL_ELIMINAR_CLIENTE = "DELETE FROM cliente WHERE run_cliente = ?";
    private static final String SQL_ELIMINAR_PERSONA = "DELETE FROM persona WHERE run_persona = ?";
    private static final String SQL_BUSCAR_POR_RUN = """
SELECT p.run_persona, p.verificador, p.primer_nombre, p.segundo_nombre, p.primer_apellido, p.segundo_apellido, p.genero
FROM persona as p
INNER JOIN cliente c ON p.run_persona = c.run_cliente
WHERE c.run_cliente = ?;
""";

    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(SQL_OBTENER_TODOS);) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    clientes.add(PersonaMapper.mapperCliente(rs));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }
        return clientes;

    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection(); PreparedStatement psVerificar = con.prepareStatement(SQL_VERIFICAR_PERSONA);) {
            psVerificar.setString(1, cliente.getRun());
            try (ResultSet rs = psVerificar.executeQuery()) {
                if (rs.next()) {
                    throw new PersistenciaException("Ya existe un cliente con ese nombre");
                }
            }

            try (PreparedStatement psPersona = con.prepareStatement("SQL_INSERTAR_PERSONA")) {
                psPersona.setString(1, cliente.getRun());
                psPersona.setString(2, cliente.getVerificadorRun());
                psPersona.setString(3, cliente.getPrimerNombre());
                psPersona.setString(4, cliente.getSegundoNombre());
                psPersona.setString(5, cliente.getPrimerApellido());
                psPersona.setString(6, cliente.getSegundoApellido());
                psPersona.setString(7, cliente.getGenero());
                psPersona.executeUpdate();
            }

            try (PreparedStatement psCliente = con.prepareStatement("SQL_INSERTAR_CLIENTE"); ) {
                psCliente.setString(1, cliente.getRun());
                psCliente.executeUpdate();
            }

        } catch (SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR);) {
            ps.setString(1, cliente.getRun());
            ps.setString(2, cliente.getVerificadorRun());
            ps.setString(3, cliente.getPrimerNombre());
            ps.setString(4, cliente.getSegundoNombre());
            ps.setString(5, cliente.getPrimerApellido());
            ps.setString(6, cliente.getSegundoApellido());
            ps.setString(7, cliente.getGenero());
            ps.setString(8, cliente.getRun());

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se encontró el cliente con run " + cliente.getRun());
            }
        } catch (SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }
    }

    @Override
    public void eliminar(String runCliente) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection();) {
            try (PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR_CLIENTE)) {
                ps.setString(1, runCliente);
                if (ps.executeUpdate() == 0) {
                    throw new PersistenciaException("No se encontro el cliente con run " + runCliente);
                }
            }
            try (PreparedStatement psPersona = con.prepareStatement(SQL_ELIMINAR_PERSONA)) {
                psPersona.setString(1, runCliente);
                psPersona.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException(e.getMessage());
        }
    }

    @Override
    public Cliente buscarPorRun(String runCliente) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_POR_RUN)) {
            ps.setString(1, runCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return PersonaMapper.mapperCliente(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar el cliente: " + e.getMessage());
        }
        return null;
    }

}
