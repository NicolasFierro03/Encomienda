package Observer;

import Estructura.Encomienda;

public class NotificacionObserver implements Observer {

    @Override
    public void update(Encomienda e) {

        String telRem = e.getRemitente() != null ? e.getRemitente().getTelefono() : "sin remitente";
        String telDes = e.getDestinatario() != null ? e.getDestinatario().getTelefono() : "sin destinatario";

        System.out.println("[Notificacion] Encomienda " + e.getId()
                + " estado=" + e.getEstado());

        System.out.println("  → Notificar REMITENTE (" + telRem + ")");
        System.out.println("  → Notificar DESTINATARIO (" + telDes + ")");
    }
}
