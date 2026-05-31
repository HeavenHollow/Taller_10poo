/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author ASUS
 */
public class MainPolimorfismo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Explicación de Polimorfismo:se Guardan hijos en contenedores de tipo Padre
        Persona p1 = new Persona();
        Persona p2 = new Estudiante(); 
        Persona p3 = new Profesor();   

        System.out.println("=== Demostración de Polimorfismo ===");
        p1.presentarse(); // Llama al de Persona
        p2.presentarse(); // Llama al de Estudiante (¡Automáticamente!)
        p3.presentarse(); // Llama al de Profesor
    }
    
}
