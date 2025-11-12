/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.trabajopractico7;

import AnimalesYComportamientoSobrescrito.Animal;
import AnimalesYComportamientoSobrescrito.Gato;
import AnimalesYComportamientoSobrescrito.Perro;
import AnimalesYComportamientoSobrescrito.Vaca;
import EmpleadosYPolimorfismo.Empleado;
import EmpleadosYPolimorfismo.EmpleadoPlanta;
import EmpleadosYPolimorfismo.EmpleadoTemporal;
import FigurasGeometricasYMetodosAbstractos.Circulo;
import FigurasGeometricasYMetodosAbstractos.Figura;
import FigurasGeometricasYMetodosAbstractos.Rectangulo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lauta
 */
public class TrabajoPractico7 {

    public static void main(String[] args) {
        //Vehículos y herencia básica
        Auto a1 = new Auto(4, "Toyota", "Corolla");
        a1.mostrarInfo();
        Vehiculo camion = new Vehiculo("IVECO", "CTY5478");
        camion.mostrarInfo();

        System.out.println("--------------------");
        System.out.println("--------------------");
        System.out.println("--------------------");

        //Figuras geométricas y métodos abstractos
        Figura[] figuras = new Figura[3];
        figuras[0] = new Circulo("Circulo Azul", 3.5);
        figuras[1] = new Rectangulo("Rectangulo Rojo", 4.0, 6.0);
        figuras[2] = new Circulo("Circulo Verde", 2.0);

        for (Figura f : figuras) {
            f.mostrarNombre();
            System.out.println("Area: " + f.calcularArea());

        }
        System.out.println("--------------------");
        System.out.println("--------------------");
        System.out.println("--------------------");

        //Empleados y polimorfismo 
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("Maria", 35, 250000, 20000));
        empleados.add(new EmpleadoTemporal("Juan", 28, 1500, 80));
        empleados.add(new EmpleadoPlanta("Lucia", 40, 300000, 30000));
        empleados.add(new EmpleadoTemporal("Pedro", 22, 1800, 60));

        for (Empleado e : empleados) {
            e.mostrarDatos();
            System.out.println("Sueldo calculado: $" + e.calcularSueldo());
        }
        System.out.println("--------------------");
        System.out.println("--------------------");
        System.out.println("--------------------");

        //Animales y comportamiento sobrescrito 
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Perro"));
        animales.add(new Vaca("Vaca"));
        animales.add(new Gato("Gato"));
         
        for(Animal e : animales){
            e.describirAnimal();
            e.hacerSonido();
        }
          
           
    }

}
