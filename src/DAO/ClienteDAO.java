package DAO;

import Estructura.Cliente;

public interface ClienteDAO {

    void guardar(Cliente c);

    Cliente obtener(String id);
}
