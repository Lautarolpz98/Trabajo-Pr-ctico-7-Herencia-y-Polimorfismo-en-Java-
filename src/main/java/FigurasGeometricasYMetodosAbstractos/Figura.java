/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FigurasGeometricasYMetodosAbstractos;

/**
 *
 * @author lauta
 */
// Clase abstracta base
public abstract class Figura {
    protected String nombre; // atributo común para todas las figuras

    // Constructor
    public Figura(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto (no tiene implementación)
    public abstract double calcularArea();

    // Método común para mostrar el nombre
    public void mostrarNombre() {
        System.out.println("Figura: " + nombre);
    }
}
