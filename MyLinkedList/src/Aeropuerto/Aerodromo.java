/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aeropuerto;
import List.*;
public class Aerodromo {

    private MyQueue<Avioneta> cola;
    private static final int CAPACIDAD = 16;

    public Aerodromo() {
        cola = new MyQueue<>(CAPACIDAD);
    }
    public void llegada(String matricula) {
        if (cola.isFull()) {
            System.out.println("Estacionamiento lleno. " + matricula + " en espera.");
            return;
        }
        cola.push(new Avioneta(matricula));
        System.out.println("Llegó: " + matricula);
    }

    public void salida() {
        if (cola.isEmpty()) {
            System.out.println("No hay avionetas en la fila.");
            return;
        }

        Avioneta a = cola.pop();
        System.out.println("Salió: " + a);
    }
    public void retirada(String matricula) {
        if (cola.isEmpty()) {
            System.out.println("Fila vacía.");
            return;
        }
        MyQueue<Avioneta> temp = new MyQueue<>(CAPACIDAD);
        boolean encontrada = false;
        while (!cola.isEmpty()) {
            Avioneta actual = cola.pop();

            if (actual.getMatricula().equals(matricula)) {
                encontrada = true;
                System.out.println("Retirada: " + matricula);
                break;
            } else {
                temp.push(actual);
            }
        }
        while (!temp.isEmpty()) {
            cola.push(temp.pop());
        }
        while (!cola.isEmpty()) {
            temp.push(cola.pop());
        }

        while (!temp.isEmpty()) {
            cola.push(temp.pop());
        }

        if (!encontrada) {
            System.out.println("No se encontró: " + matricula);
        }
    }

    public void mostrar() {
        System.out.print("Fila: ");
        MyQueue<Avioneta> temp = new MyQueue<>(CAPACIDAD);

        while (!cola.isEmpty()) {
            Avioneta a = cola.pop();
            System.out.print(a + " ");
            temp.push(a);
        }
        while (!temp.isEmpty()) {
            cola.push(temp.pop());
        }
        System.out.println();
    }
}
