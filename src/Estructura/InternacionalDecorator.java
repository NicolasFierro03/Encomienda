/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructura;

public class InternacionalDecorator implements Tarifa {

    private final Tarifa tarifa;

    public InternacionalDecorator(Tarifa tarifa) {
        this.tarifa = tarifa;
    }

    @Override
    public double calcular() {
        return tarifa.calcular() + 1500;
    }
}
