package Estructura;

public class Direccion {

    private String ciudad;
    private String detalle;

    public Direccion(String ciudad, String detalle) {
        this.ciudad = ciudad;
        this.detalle = detalle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getDetalle() {
        return detalle;
    }

    @Override
    public String toString() {
        return detalle + ", " + ciudad;
    }
}
