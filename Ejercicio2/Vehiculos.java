/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author ASUS
 */
public class Vehiculos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Vehiculo miAuto = new Vehiculo();
        Bicicleta miBici = new Bicicleta();

        System.out.println("--- Probando Sobrescritura ---");
        miAuto.moverse();
        miBici.moverse(); 
    }
    
}
