package Observer;

import DAO.GuiaDAO;
import Estructura.Encomienda;
import Estructura.EncomiendaEstado;
import Estructura.GuiaEnvio;

public class GuiaObserver implements Observer {

    private final GuiaDAO guiaDAO;

    public GuiaObserver(GuiaDAO guiaDAO) {
        this.guiaDAO = guiaDAO;
    }

    @Override
    public void update(Encomienda e) {

        if (e.getEstado() == EncomiendaEstado.GUIA_GENERADA) {

            String numeroGuia = "NG-" + e.getId();

            GuiaEnvio g = new GuiaEnvio(null, e, numeroGuia);

            GuiaEnvio saved = guiaDAO.guardar(g);
            System.out.println("[GuiaObserver] Guía persistida: " + saved);
        }
    }

}
