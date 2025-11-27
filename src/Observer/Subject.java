package Observer;

import Estructura.Encomienda;
import java.util.ArrayList;
import java.util.List;

public class Subject {

    private final List<Observer> observers = new ArrayList<>();

    public void agregar(Observer o) {
        observers.add(o);
    }

    public void eliminar(Observer o) {
        observers.remove(o);
    }

    protected void notifyObservers(Encomienda e) {
        for (Observer o : observers) {
            try {
                o.update(e);
            } catch (Exception ex) {
                System.err.println("Error en observer: " + ex.getMessage());
            }
        }
    }
}
