package Estructura;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Factura {

    private String id;
    private Encomienda encomienda;
    private LocalDateTime fecha;
    private BigDecimal valor;

    public Factura(String id, Encomienda encomienda, double valor) {
        this.id = id;
        this.encomienda = encomienda;
        this.valor = BigDecimal.valueOf(valor);
        this.fecha = LocalDateTime.now();
    }

    public Factura(String id, Encomienda encomienda, LocalDateTime fecha, BigDecimal valor) {
        this.id = id;
        this.encomienda = encomienda;
        this.fecha = fecha;
        this.valor = valor;
    }

    public String getId() {
        return id;
    }

    public Encomienda getEncomienda() {
        return encomienda;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEncomienda(Encomienda encomienda) {
        this.encomienda = encomienda;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Factura {" +
                "id='" + id + '\'' +
                ", encomienda=" + (encomienda != null ? encomienda.getId() : "null") +
                ", fecha=" + fecha +
                ", valor=" + valor +
                '}';
    }
}
