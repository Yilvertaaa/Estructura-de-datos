/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Aeropuerto;

/**
 *
 * @author yilve
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Aerodromo a = new Aerodromo();

        a.llegada("A1");
        a.llegada("A2");
        a.llegada("A3");

        a.mostrar();

        a.salida(); 
        a.mostrar();

        a.retirada("A3"); 
        a.mostrar();
    }
    
}
