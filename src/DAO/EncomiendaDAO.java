package DAO;

import Estructura.Encomienda;

public interface EncomiendaDAO {

    Encomienda guardar(Encomienda e);

    void actualizar(Encomienda e);

    Encomienda obtener(String id);
}
