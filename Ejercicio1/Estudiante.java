/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author ASUS
 */
public class Estudiante extends Persona {
    @Override // Sobrescribe el método del padre
    public void presentarse() {
        System.out.println("Hola, soy un estudiante y estoy listo para aprender.");
    }
}
