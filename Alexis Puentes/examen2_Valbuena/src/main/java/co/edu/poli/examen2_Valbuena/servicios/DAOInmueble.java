package co.edu.poli.examen2_Valbuena.servicios;

import co.edu.poli.examen2_Valbuena.modelo.Apartamento;
import co.edu.poli.examen2_Valbuena.modelo.Casa;
import co.edu.poli.examen2_Valbuena.modelo.Inmueble;
import co.edu.poli.examen2_Valbuena.modelo.Propietario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class DAOInmueble implements CRUD<Inmueble> {

    @Override
    public String create(Inmueble i) throws Exception {
        Connection con = ConexionBD.getInstancia().getConexion();
        con.setAutoCommit(false);

        String SQL_INSERT_INMUEBLE = "INSERT INTO inmueble (numero, fecha_compra, estado, propietario_id) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(SQL_INSERT_INMUEBLE);
        ps.setInt(1, i.getNumero());
        ps.setString(2, i.getFechaCompra());
        ps.setBoolean(3, i.isEstado());
        ps.setInt(4, i.getPropietario().getId());
        ps.executeUpdate();

        String SQL_INSERT_APARTAMENTO = "INSERT INTO inmueble_apartamento (numero, numero_piso) VALUES (?, ?)";
        String SQL_INSERT_CASA = "INSERT INTO inmueble_casa (numero, cantidad_pisos) VALUES (?, ?)";
        String sql = (i instanceof Apartamento) ? SQL_INSERT_APARTAMENTO : SQL_INSERT_CASA;
        ps = con.prepareStatement(sql);
        ps.setInt(1, i.getNumero());
        if (i instanceof Apartamento)
            ps.setInt(2, ((Apartamento) i).getNumeroPiso());
        else
            ps.setInt(2, ((Casa) i).getCantidadPisos());

        try {
            ps.executeUpdate();
            con.commit();
            return "✔ " + i.getClass().getSimpleName() + " [" + i.getNumero() + "] guardado correctamente.";
        } catch (Exception e) {
            con.rollback();
            return e.getMessage();
        } finally {
            con.setAutoCommit(true);
        }
    }

    @Override
    public <K> Inmueble readone(K num) throws Exception {
        Connection con = ConexionBD.getInstancia().getConexion();

        String SQL_SELECT_APARTAMENTO = "SELECT i.numero, i.fecha_compra, i.estado, "
                + "p.id AS propietario_id, p.nombre AS propietario_nombre, "
                + "a.numero_piso "
                + "FROM inmueble_apartamento a "
                + "INNER JOIN inmueble i ON a.numero = i.numero "
                + "INNER JOIN propietario p ON i.propietario_id = p.id "
                + "WHERE a.numero = ?";
        PreparedStatement ps = con.prepareStatement(SQL_SELECT_APARTAMENTO);
        ps.setInt(1, (Integer) num);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Apartamento(
                rs.getInt("numero"),
                rs.getString("fecha_compra"),
                rs.getBoolean("estado"),
                new Propietario(rs.getInt("propietario_id"), rs.getString("propietario_nombre")),
                rs.getInt("numero_piso")
            );
        }

        String SQL_SELECT_CASA = "SELECT i.numero, i.fecha_compra, i.estado, "
                + "p.id AS propietario_id, p.nombre AS propietario_nombre, "
                + "c.cantidad_pisos "
                + "FROM inmueble_casa c "
                + "INNER JOIN inmueble i ON c.numero = i.numero "
                + "INNER JOIN propietario p ON i.propietario_id = p.id "
                + "WHERE c.numero = ?";
        ps = con.prepareStatement(SQL_SELECT_CASA);
        ps.setInt(1, (Integer) num);
        rs = ps.executeQuery();
        if (rs.next()) {
            return new Casa(
                rs.getInt("numero"),
                rs.getString("fecha_compra"),
                rs.getBoolean("estado"),
                new Propietario(rs.getInt("propietario_id"), rs.getString("propietario_nombre")),
                rs.getInt("cantidad_pisos")
            );
        }
        return null;
    }

    @Override
    public List<Inmueble> readall() {
        return null;
    }
}