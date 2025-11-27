package Observer;

import DAO.FacturaDAO;
import Estructura.Encomienda;
import Estructura.EncomiendaEstado;
import Estructura.Factura;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FacturaObserver implements Observer {

    private final FacturaDAO facturaDAO;

    public FacturaObserver(FacturaDAO facturaDAO) {
        this.facturaDAO = facturaDAO;
    }

    @Override
    public void update(Encomienda e) {

        if (e.getEstado() == EncomiendaEstado.FACTURADA) {

            BigDecimal total = BigDecimal.valueOf(e.getTarifa());

            Factura f = new Factura(null, e, LocalDateTime.now(), total);

            Factura saved = facturaDAO.guardar(f);
            System.out.println("[FacturaObserver] Factura persistida: " + saved);
        }
    }
}
