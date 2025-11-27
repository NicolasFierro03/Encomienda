package DAO;

import Conexion.ConexionDerby;
import Estructura.Cliente;
import Estructura.Direccion;
import Estructura.Encomienda;
import Estructura.EncomiendaEstado;
import java.sql.*;

public class EncomiendaDAOImpl implements EncomiendaDAO {

    private int secuencia = 1;

    @Override
    public Encomienda guardar(Encomienda e) {

        if (e.getId() == null || e.getId().isBlank()) {
            e.setId("E" + (secuencia++));
        }

        try (Connection conn = ConexionDerby.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO encomiendas("
                    + "id, remitente_id, destinatario_id, peso, volumen, ciudad_destino, "
                    + "detalle_destino, urgente, internacional, tarifa, estado"
                    + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setString(1, e.getId());
            ps.setString(2, e.getRemitente().getId());
            ps.setString(3, e.getDestinatario().getId());
            ps.setDouble(4, e.getPeso());
            ps.setDouble(5, e.getVolumen());
            ps.setString(6, e.getDestino().getCiudad());
            ps.setString(7, e.getDestino().getDetalle());
            ps.setBoolean(8, e.isUrgente());
            ps.setBoolean(9, e.isInternacional());
            ps.setDouble(10, e.getTarifa());
            ps.setString(11, e.getEstado().toString());

            ps.executeUpdate();
            return e;

        } catch (SQLException ex) {
            System.out.println("Error guardando encomienda: " + ex.getMessage());
        }

        return null;
    }

    @Override
    public void actualizar(Encomienda e) {
        try (Connection conn = ConexionDerby.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE encomiendas SET "
                    + "remitente_id=?, destinatario_id=?, peso=?, volumen=?, ciudad_destino=?, "
                    + "detalle_destino=?, urgente=?, internacional=?, tarifa=?, estado=? "
                    + "WHERE id=?"
            );

            ps.setString(1, e.getRemitente().getId());
            ps.setString(2, e.getDestinatario().getId());
            ps.setDouble(3, e.getPeso());
            ps.setDouble(4, e.getVolumen());
            ps.setString(5, e.getDestino().getCiudad());
            ps.setString(6, e.getDestino().getDetalle());
            ps.setBoolean(7, e.isUrgente());
            ps.setBoolean(8, e.isInternacional());
            ps.setDouble(9, e.getTarifa());
            ps.setString(10, e.getEstado().toString());
            ps.setString(11, e.getId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Error actualizando encomienda: " + ex.getMessage());
        }
    }

    @Override
    public Encomienda obtener(String id) {

        try (Connection conn = ConexionDerby.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM encomiendas WHERE id = ?"
            );
            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Cliente remitente = new Cliente(
                        rs.getString("remitente_id"),
                        "N/A",
                        "N/A"
                );

                Cliente destinatario = new Cliente(
                        rs.getString("destinatario_id"),
                        "N/A",
                        "N/A"
                );

                Direccion dir = new Direccion(
                        rs.getString("ciudad_destino"),
                        rs.getString("detalle_destino")
                );

                Encomienda e = new Encomienda(
                        rs.getString("id"),
                        remitente,
                        destinatario,
                        rs.getDouble("peso"),
                        rs.getDouble("volumen"),
                        dir,
                        rs.getBoolean("urgente"),
                        rs.getBoolean("internacional")
                );

                e.setTarifa(rs.getDouble("tarifa"));
                e.setEstado(EncomiendaEstado.valueOf(rs.getString("estado")));

                return e;
            }

        } catch (SQLException ex) {
            System.out.println("Error obteniendo encomienda: " + ex.getMessage());
        }

        return null;
    }
}
