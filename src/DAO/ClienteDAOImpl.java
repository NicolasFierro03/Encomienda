package DAO;

import Conexion.ConexionDerby;
import Estructura.Cliente;
import java.sql.*;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public void guardar(Cliente c) {
        try (Connection conn = ConexionDerby.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO Cliente(id, nombre, telefono) VALUES (?, ?, ?)"
            );

            ps.setString(1, c.getId());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getTelefono());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error guardando cliente: " + e.getMessage());
        }
    }

    @Override
    public Cliente obtener(String id) {

        try (Connection conn = ConexionDerby.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM Cliente WHERE id = ?"
            );
            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Cliente(
                        rs.getString("id"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error obteniendo cliente: " + e.getMessage());
        }

        return null;
    }
}
