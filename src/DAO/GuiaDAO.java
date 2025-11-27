package DAO;

import Estructura.GuiaEnvio;
import java.util.List;

public interface GuiaDAO {

    GuiaEnvio guardar(GuiaEnvio g);

    GuiaEnvio buscarPorId(String id);

    List<GuiaEnvio> listarTodas();
}
