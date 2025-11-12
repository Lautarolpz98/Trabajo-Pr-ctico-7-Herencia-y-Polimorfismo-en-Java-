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
    protected String nombre; 

   
    public Figura(String nombre) {
        this.nombre = nombre;
    }

    
    public abstract double calcularArea();

   
    public void mostrarNombre() {
        System.out.println("Figura: " + nombre);
    }
}
