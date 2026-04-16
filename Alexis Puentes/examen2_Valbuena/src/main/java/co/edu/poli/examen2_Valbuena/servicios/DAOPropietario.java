package co.edu.poli.examen2_Valbuena.servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import co.edu.poli.examen2_Valbuena.modelo.Propietario;

public class DAOPropietario {

    public List<Propietario> readall() throws Exception {
        Connection con = ConexionBD.getInstancia().getConexion();
        List<Propietario> lista = new ArrayList<>();

        String SQL = "SELECT id, nombre FROM propietario";

        PreparedStatement ps = con.prepareStatement(SQL);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Propietario p = new Propietario(
                rs.getInt("id"),
                rs.getString("nombre")
            );
            lista.add(p);
        }

        return lista;
    }
}