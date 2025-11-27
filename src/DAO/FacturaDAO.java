package DAO;

import Estructura.Factura;

public interface FacturaDAO {

    Factura guardar(Factura f);

    Factura obtenerPorId(String id);

    Factura obtenerPorEncomienda(String idEncomienda);

}
