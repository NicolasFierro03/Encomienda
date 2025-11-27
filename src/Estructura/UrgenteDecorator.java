/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructura;

public class UrgenteDecorator implements Tarifa {

    private final Tarifa tarifa;

    public UrgenteDecorator(Tarifa tarifa) {
        this.tarifa = tarifa;
    }

    @Override
    public double calcular() {
        return tarifa.calcular() + 2000;
    }
}
