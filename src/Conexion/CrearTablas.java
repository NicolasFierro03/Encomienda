package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CrearTablas {

    private static final String URL = "jdbc:derby:BDEncomiendas;create=true";

    public static void crear() {
        try (Connection conn = DriverManager.getConnection(URL)) {

            crearTablaClientes(conn);
            crearTablaDirecciones(conn);
            crearTablaEncomiendas(conn);
            crearTablaGuias(conn);
            crearTablaFacturas(conn);

            System.out.println("Todas las tablas fueron verificadas/creadas correctamente.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void crearTablaClientes(Connection conn) {
        String sql = """
                CREATE TABLE Cliente (
                    id VARCHAR(10) PRIMARY KEY,
                    nombre VARCHAR(100),
                    telefono VARCHAR(20)
                )
                """;
        ejecutar(conn, sql, "Cliente");
    }

    private static void crearTablaDirecciones(Connection conn) {
        String sql = """
                CREATE TABLE Direccion (
                    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    ciudad VARCHAR(50),
                    detalle VARCHAR(200)
                )
                """;
        ejecutar(conn, sql, "Direccion");
    }

    private static void crearTablaEncomiendas(Connection conn) {
        String sql = """
                CREATE TABLE Encomiendas (
                    id VARCHAR(10) PRIMARY KEY,
                    remitente_id VARCHAR(10),
                    destinatario_id VARCHAR(10),
                    peso DOUBLE,
                    volumen DOUBLE,
                    ciudad_destino VARCHAR(50),
                    detalle_destino VARCHAR(200),
                    urgente BOOLEAN,
                    internacional BOOLEAN,
                    tarifa DOUBLE,
                    estado VARCHAR(20),
                    FOREIGN KEY (remitente_id) REFERENCES Cliente(id),
                    FOREIGN KEY (destinatario_id) REFERENCES Cliente(id)
                )
                """;
        ejecutar(conn, sql, "Encomiendas");
    }

    private static void crearTablaGuias(Connection conn) {
        String sql = """
                CREATE TABLE GuiaEnvio (
                    id VARCHAR(10) PRIMARY KEY,
                    encomienda_id VARCHAR(10) NOT NULL,
                    numero_guia VARCHAR(50),
                    fecha TIMESTAMP,
                    FOREIGN KEY (encomienda_id) REFERENCES Encomiendas(id)
                )
                """;
        ejecutar(conn, sql, "GuiaEnvio");
    }

    private static void crearTablaFacturas(Connection conn) {
        String sql = """
                CREATE TABLE Factura (
                    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    encomienda_id VARCHAR(10) NOT NULL,
                    fecha TIMESTAMP NOT NULL,
                    valor DECIMAL(10,2) NOT NULL,
                    FOREIGN KEY (encomienda_id) REFERENCES Encomiendas(id)
                )
                """;
        ejecutar(conn, sql, "Factura");
    }

    private static void ejecutar(Connection conn, String sql, String nombreTabla) {
        try (Statement st = conn.createStatement()) {
            st.execute(sql);
            System.out.println("Tabla creada: " + nombreTabla);
        } catch (SQLException e) {
            if ("X0Y32".equals(e.getSQLState())) {
                System.out.println("La tabla " + nombreTabla + " ya existe.");
            } else {
                System.out.println("Error creando tabla " + nombreTabla);
                e.printStackTrace();
            }
        }
    }
}
