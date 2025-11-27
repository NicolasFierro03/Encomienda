package Main;

import DAO.*;
import Estructura.*;
import Observer.*;
import java.util.Scanner;
import Conexion.*;

public class Interfaz {

    public static void main(String[] args) {

        CrearTablas.crear();

        Scanner sc = new Scanner(System.in);

        EncomiendaDAO encomiendaDAO = new EncomiendaDAOImpl();
        ClienteDAO clienteDAO = new ClienteDAOImpl();
        GuiaDAO guiaDAO = new GuiaDAOImpl();
        FacturaDAO facturaDAO = new FacturaDAOImpl();

        EncomiendaManager manager = EncomiendaManager.getInstance(
                encomiendaDAO,
                clienteDAO,
                guiaDAO,
                facturaDAO
        );

        while (true) {
            System.out.println("""
                               
                               ===== MENÚ PRINCIPAL =====
                               ¿Qué desea hacer?
                               
                               1. Registrar cliente
                               2. Registrar encomienda
                               3. Calcular tarifa
                               4. Generar factura
                               5. Buscar encomienda
                               6. Mostrar factura
                               0. Salir
                               ===========================
                               """);

            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("\n=== REGISTRAR CLIENTE ===");
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = sc.nextLine();

                    Cliente nuevo = new Cliente(id, nombre, tel);
                    clienteDAO.guardar(nuevo);

                    System.out.println("Cliente registrado correctamente.\n");
                    break;

                case 2:
                    System.out.println("\n=== REGISTRAR ENCOMIENDA ===");

                    System.out.println("Datos remitente");
                    System.out.print("ID remitente: ");
                    String idR = sc.nextLine();
                    System.out.print("Nombre remitente: ");
                    String nombreR = sc.nextLine();
                    System.out.print("Teléfono remitente: ");
                    String telR = sc.nextLine();

                    Cliente remitente = new Cliente(idR, nombreR, telR);
                    clienteDAO.guardar(remitente);

                    System.out.print("ID destinatario: ");
                    String idDes = sc.nextLine();
                    Cliente destinatario = clienteDAO.obtener(idDes);

                    if (destinatario == null) {
                        System.out.println("No existe ese destinatario.");
                        break;
                    }

                    System.out.print("Peso (kg): ");
                    double peso = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Ciudad destino: ");
                    String ciudad = sc.nextLine();
                    System.out.print("Dirección destino: ");
                    String detalle = sc.nextLine();
                    Direccion dir = new Direccion(ciudad, detalle);

                    System.out.print("ID de la encomienda: ");
                    String idEnc = sc.nextLine();

                    System.out.print("¿Es urgente? (s/n): ");
                    boolean urgente = sc.nextLine().equalsIgnoreCase("s");

                    System.out.print("¿Es internacional? (s/n): ");
                    boolean internacional = sc.nextLine().equalsIgnoreCase("s");

                    Encomienda enc = new Encomienda(
                            idEnc,
                            remitente,
                            destinatario,
                            peso,
                            0.5,
                            dir,
                            urgente,
                            internacional
                    );

                    Encomienda guardada = manager.registrarEncomienda(enc);

                    System.out.println("Encomienda registrada: " + guardada.getId() + "\n");
                    break;

                case 3:
                    System.out.println("\n=== CALCULAR TARIFA ===");
                    System.out.print("ID encomienda: ");
                    String idE = sc.nextLine();

                    double tarifa = manager.calcularTarifa(idE);
                    if (tarifa != -1) {
                        System.out.println("Tarifa aplicada: $" + tarifa + "\n");
                    }
                    break;

                case 4:
                    System.out.println("\n=== GENERAR FACTURA ===");
                    System.out.print("ID encomienda: ");
                    String idF = sc.nextLine();

                    Factura factura = manager.generarFactura(idF);

                    if (factura != null) {
                        System.out.println("Factura generada con ID: " + factura.getId() + "\n");
                    } else {
                        System.out.println("No se pudo generar la factura.\n");
                    }
                    break;

                case 5:
                    System.out.println("\n=== BUSCAR ENCOMIENDA ===");
                    System.out.print("ID encomienda: ");
                    String idB = sc.nextLine();

                    manager.mostrarEncomienda(idB);
                    System.out.println();
                    break;

                case 6:
                    System.out.println("\n=== MOSTRAR FACTURA ===");
                    System.out.print("ID factura: ");
                    String idFac = sc.nextLine();

                    Factura fac = facturaDAO.obtenerPorId(idFac);

                    if (fac != null) {
                        System.out.println(fac);
                    } else {
                        System.out.println("No existe una factura con ese ID.\n");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    return;

                default:
                    System.out.println("Opción inválida.\n");
            }
        }
    }
}
