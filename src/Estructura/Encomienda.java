package Estructura;

import Observer.Subject;

public class Encomienda extends Subject {

    private String id;
    private Cliente remitente;
    private Cliente destinatario;
    private double peso;
    private double volumen;
    private Direccion destino;
    private boolean urgente;
    private boolean internacional;

    private double tarifa;
    private EncomiendaEstado estado;

    public Encomienda(String id, Cliente remitente, Cliente destinatario, double peso, double volumen, Direccion destino, boolean urgente, boolean internacional) {
        this.id = id;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.peso = peso;
        this.volumen = volumen;
        this.destino = destino;
        this.urgente = urgente;
        this.internacional = internacional;
        this.tarifa = 0.0;
        this.estado = EncomiendaEstado.REGISTRADO;
    }

    public Encomienda(String id) {
        this.id = id;
    }

    public Encomienda() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Cliente getRemitente() {
        return remitente;
    }

    public Cliente getDestinatario() {
        return destinatario;
    }

    public double getPeso() {
        return peso;
    }

    public double getVolumen() {
        return volumen;
    }

    public Direccion getDestino() {
        return destino;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public double calcularTarifa() {
        double tarifaa = 5000;
        tarifaa += peso * 1000;
        tarifaa += volumen * 2000;
        return tarifaa;
    }

    public boolean isInternacional() {
        return internacional;
    }

    public double getTarifa() {
        return tarifa;
    }

    public EncomiendaEstado getEstado() {
        return estado;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;

        notifyObservers(this);
    }

    public void setEstado(EncomiendaEstado estado) {
        this.estado = estado;

        notifyObservers(this);
    }

    @Override
    public String toString() {
        return "Encomienda{id=" + id
                + ", remitente=" + remitente
                + ", destinatario=" + destinatario
                + ", peso=" + peso
                + ", volumen=" + volumen
                + ", destino=" + destino
                + ", urgente=" + urgente
                + ", internacional=" + internacional
                + ", tarifa=" + tarifa
                + ", estado=" + estado + "}";
    }
}
