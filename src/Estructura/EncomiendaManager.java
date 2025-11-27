package Estructura;

import DAO.ClienteDAO;
import DAO.EncomiendaDAO;
import DAO.FacturaDAO;
import DAO.GuiaDAO;
import Observer.FacturaObserver;
import Observer.GuiaObserver;
import Observer.NotificacionObserver;

public class EncomiendaManager {

    private static EncomiendaManager instancia;

    private final EncomiendaDAO encomiendaDAO;
    private final ClienteDAO clienteDAO;
    private final GuiaDAO guiaDAO;
    private final FacturaDAO facturaDAO;

    private EncomiendaManager(EncomiendaDAO encomiendaDAO, ClienteDAO clienteDAO,
            GuiaDAO guiaDAO, FacturaDAO facturaDAO) {
        this.encomiendaDAO = encomiendaDAO;
        this.clienteDAO = clienteDAO;
        this.guiaDAO = guiaDAO;
        this.facturaDAO = facturaDAO;
    }

    public static EncomiendaManager getInstance(EncomiendaDAO encomiendaDAO,
            ClienteDAO clienteDAO,
            GuiaDAO guiaDAO,
            FacturaDAO facturaDAO) {

        if (instancia == null) {
            instancia = new EncomiendaManager(encomiendaDAO, clienteDAO, guiaDAO, facturaDAO);
        }
        return instancia;
    }

    public Encomienda registrarEncomienda(Encomienda e) {

      
        e.agregar(new NotificacionObserver());
        e.agregar(new GuiaObserver(guiaDAO));
        e.agregar(new FacturaObserver(facturaDAO));

        // Guardar en BD
        Encomienda nueva = encomiendaDAO.guardar(e);

        // Estado inicial
        nueva.setEstado(EncomiendaEstado.REGISTRADO);

        encomiendaDAO.actualizar(nueva);

        return nueva;
    }

    public double calcularTarifa(String id) {
        Encomienda e = encomiendaDAO.obtener(id);

        if (e == null) {
            System.out.println("No existe la encomienda: " + id);
            return -1;
        }

        Tarifa tarifa = new TarifaBase(e);

        if (e.isUrgente()) {
            tarifa = new UrgenteDecorator(tarifa);
        }
        if (e.isInternacional()) {
            tarifa = new InternacionalDecorator(tarifa);
        }

        double total = tarifa.calcular();

        e.setTarifa(total);
        encomiendaDAO.actualizar(e);

        return total;
    }

  
    public void generarGuia(String id) {
        Encomienda e = encomiendaDAO.obtener(id);

        if (e == null) {
            System.out.println("No existe la encomienda: " + id);
            return;
        }

        // ⭐ Restaurar observers
        e.agregar(new NotificacionObserver());
        e.agregar(new GuiaObserver(guiaDAO));
        e.agregar(new FacturaObserver(facturaDAO));

        e.setEstado(EncomiendaEstado.GUIA_GENERADA);
        encomiendaDAO.actualizar(e);
    }


  public Factura generarFactura(String id) {

    Encomienda e = encomiendaDAO.obtener(id);

    if (e == null) {
        System.out.println("No se puede generar factura. Encomienda NO existe: " + id);
        return null;
    }

    
    e.agregar(new NotificacionObserver());
    e.agregar(new GuiaObserver(guiaDAO));
    e.agregar(new FacturaObserver(facturaDAO));

   
    e.setEstado(EncomiendaEstado.FACTURADA);

  
    return facturaDAO.obtenerPorEncomienda(id);
}

  
    public void mostrarEncomienda(String id) {
        Encomienda e = encomiendaDAO.obtener(id);

        if (e == null) {
            System.out.println("Encomienda no existe: " + id);
            return;
        }

        System.out.println(">>> Encomienda encontrada:\n" + e);
    }
}
