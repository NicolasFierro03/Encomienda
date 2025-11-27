package DAO;

import Estructura.Encomienda;
import Estructura.Factura;

import java.sql.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

public class FacturaDAOImpl implements FacturaDAO {

    private static final String URL = "jdbc:derby:BDEncomiendas;create=true";

    @Override
    public Factura guardar(Factura f) {
        String sql = "INSERT INTO Factura (encomienda_id, fecha, valor) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, f.getEncomienda().getId());
            ps.setTimestamp(2, Timestamp.valueOf(f.getFecha()));
            ps.setBigDecimal(3, f.getValor());

            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                f.setId(keys.getString(1));
            }

            return f;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Factura obtenerPorId(String id) {
        String sql = "SELECT * FROM Factura WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapFactura(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Factura obtenerPorEncomienda(String idEncomienda) {
        String sql = "SELECT * FROM Factura WHERE encomienda_id = ?";

        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idEncomienda);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapFactura(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Factura mapFactura(ResultSet rs) throws SQLException {

        String id = rs.getString("id");
        String encomiendaId = rs.getString("encomienda_id");
        BigDecimal valor = rs.getBigDecimal("valor");
        LocalDateTime fecha = rs.getTimestamp("fecha").toLocalDateTime();

        Encomienda enc = new Encomienda();
        enc.setId(encomiendaId);

        return new Factura(id, enc, fecha, valor);
    }
}
