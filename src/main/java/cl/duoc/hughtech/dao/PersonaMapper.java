package cl.duoc.hughtech.dao;

import cl.duoc.hughtech.model.Cliente;
import cl.duoc.hughtech.model.Tecnico;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Set;

public class PersonaMapper {

    private PersonaMapper() {}

    public static Cliente mapperCliente(ResultSet rs) throws SQLException {
        String run = rs.getString("run_persona");
        String verificadorRun = rs.getString("verificador");
        String primerNombre = rs.getString("primer_nombre");
        String segundoNombre = rs.getString("segundo_nombre");
        String primerApellido = rs.getString("primer_apellido");
        String segundoApellido = rs.getString("segundo_apellido");
        String genero = rs.getString("genero");

        return new Cliente(run, verificadorRun, primerNombre, segundoNombre, primerApellido, segundoApellido, genero);
    }

    public static Tecnico mapperTecnico(ResultSet rs, Set<String> especialidades) throws SQLException {
        String run = rs.getString("run_persona");
        String verificadorRun = rs.getString("verificador");
        String primerNombre = rs.getString("primer_nombre");
        String segundoNombre = rs.getString("segundo_nombre");
        String primerApellido = rs.getString("primer_apellido");
        String segundoApellido = rs.getString("segundo_apellido");
        String genero = rs.getString("genero");
        int idTecnico = rs.getInt("id_tecnico");

        return new Tecnico(run, verificadorRun, primerNombre, segundoNombre, primerApellido, segundoApellido, genero, idTecnico, especialidades);
    }
}
