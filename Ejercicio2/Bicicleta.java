/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author ASUS
 */
public class Bicicleta extends Vehiculo {
    @Override
   /*ejercicio 3 error  -> public void moverse(int velocidad) 
    System.out.println("Moviéndose a " + velocidad + " km/h");*/
    public void moverse() {
        System.out.println("La bicicleta se mueve pedaleando por la ciclovía.");
    }
}