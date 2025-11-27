/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructura;

public class TarifaBase implements Tarifa {

    private final Encomienda encomienda;

    public TarifaBase(Encomienda e) {
        this.encomienda = e;
    }

    @Override
    public double calcular() {
        double tarifa = 5000;
        tarifa += encomienda.getPeso() * 1000;
        tarifa += encomienda.getVolumen() * 2000;
        return tarifa;
    }
}
