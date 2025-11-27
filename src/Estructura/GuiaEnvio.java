package Estructura;

import java.time.LocalDateTime;

public class GuiaEnvio {

    private String id;
    private Encomienda encomienda;
    private String numeroGuia;
    private LocalDateTime fecha;

    public GuiaEnvio(String id, Encomienda encomienda, String numeroGuia) {
        this.id = id;
        this.encomienda = encomienda;
        this.numeroGuia = numeroGuia;
        this.fecha = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Encomienda getEncomienda() {
        return encomienda;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "GuiaEnvio{"
                + "id='" + id + '\''
                + ", numeroGuia='" + numeroGuia + '\''
                + ", encomiendaId='" + (encomienda != null ? encomienda.getId() : "null") + '\''
                + ", fecha=" + fecha
                + '}';
    }
}
