/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EmpleadosYPolimorfismo;

/**
 *
 * @author lauta
 */
public class EmpleadoPlanta extends Empleado {
    private double sueldoFijo;
    private double bono;

    public EmpleadoPlanta(String nombre, int edad, double sueldoFijo, double bono) {
        super(nombre, edad);
        this.sueldoFijo = sueldoFijo;
        this.bono = bono;
    }

    @Override
    public double calcularSueldo() {
        return sueldoFijo + bono;
    }

    @Override
    public String toString() {
        return nombre + " (Planta) - Sueldo: $" + calcularSueldo();
    }
}
