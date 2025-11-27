package DAO;

import Conexion.ConexionDerby;
import Estructura.Encomienda;
import Estructura.GuiaEnvio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuiaDAOImpl implements GuiaDAO {

    private int secuencia = 1;

    @Override
    public GuiaEnvio guardar(GuiaEnvio g) {

        if (g.getId() == null || g.getId().isBlank()) {
            g.setId("G" + secuencia++);
        }

        String sql = "INSERT INTO GuiaEnvio (id, encomienda_id, numero_guia, fecha) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDerby.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, g.getId());
            ps.setString(2, g.getEncomienda().getId());
            ps.setString(3, g.getNumeroGuia());
            ps.setTimestamp(4, Timestamp.valueOf(g.getFecha()));

            ps.executeUpdate();
            return g;

        } catch (SQLException e) {
            System.out.println("Error guardando guía: " + e.getMessage());
            return null;
        }
    }

    @Override
    public GuiaEnvio buscarPorId(String id) {

        String sql = "SELECT * FROM GuiaEnvio WHERE id = ?";

        try (Connection conn = ConexionDerby.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Encomienda encomienda = new Encomienda(rs.getString("encomienda_id"));

                GuiaEnvio g = new GuiaEnvio(
                        rs.getString("id"),
                        encomienda,
                        rs.getString("numero_guia")
                );

                Timestamp ts = rs.getTimestamp("fecha");
                if (ts != null) {
                    g.getFecha();

                }

                return g;
            }

        } catch (SQLException e) {
            System.out.println("Error buscando guía: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<GuiaEnvio> listarTodas() {

        List<GuiaEnvio> lista = new ArrayList<>();
        String sql = "SELECT * FROM GuiaEnvio";

        try (Connection conn = ConexionDerby.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Encomienda encomienda = new Encomienda(rs.getString("encomienda_id"));

                GuiaEnvio g = new GuiaEnvio(
                        rs.getString("id"),
                        encomienda,
                        rs.getString("numero_guia")
                );

                Timestamp ts = rs.getTimestamp("fecha");
                if (ts != null) {
                    g.getId();
                }

                lista.add(g);
            }

        } catch (SQLException e) {
            System.out.println("Error listando guías: " + e.getMessage());
        }

        return lista;
    }
}
