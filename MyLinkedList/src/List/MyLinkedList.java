/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package List;

public class MyLinkedList<T> {

    private Node<T> head;

    // Agregar al final
    public void addLast(T val) {

        Node<T> n = new Node<>(val);
        Node<T> p = head;

        if (p == null) {
            head = n;
        } else {
            while (p.getNext() != null) {
                p = p.getNext();
            }
            p.setNext(n);
        }
    }

    // Agregar al inicio
    public void addFirst(T val) {
        Node<T> n = new Node<>(val);
        n.setNext(head);
        head = n;
    }

    // Imprimir lista
    public void print() {
        Node<T> p = head;

        while (p != null) {
            System.out.print(p.getData() + " ");
            p = p.getNext();
        }
    }

    /**
     * Retorna la posicion del valor buscado
     * @return -1 Si no lo encuentra
     */
    public int encontrarPosicion(T valor) {
        Node<T> p = head;
        int pos = 0;

        while (p != null) {
            if (p.getData().equals(valor)) {
                return pos;
            }
            p = p.getNext();
            pos++;
        }

        return -1;
    }

    /**
     * Elimina un nodo (puede estar en cabeza, medio o cola)
     */
    public void delete(T val) {

        if (head == null) return;

        // Caso: eliminar cabeza
        if (head.getData().equals(val)) {
            head = head.getNext();
            return;
        }

        Node<T> p = head;

        while (p.getNext() != null) {
            if (p.getNext().getData().equals(val)) {
                p.setNext(p.getNext().getNext());
                return;
            }
            p = p.getNext();
        }
    }

    /**
     * Inserta en una posición específica
     */
    public void add(T val, int pos) {

        Node<T> n = new Node<>(val);

        // Insertar en la cabeza
        if (pos == 0) {
            n.setNext(head);
            head = n;
            return;
        }

        Node<T> p = head;
        int i = 0;

        while (p != null && i < pos - 1) {
            p = p.getNext();
            i++;
        }

        if (p == null) {
            System.out.println("Posición fuera de rango");
            return;
        }

        n.setNext(p.getNext());
        p.setNext(n);
    }
    public int size() {
        Node<T> p = head;
        int count = 0;

        while (p != null) {
            count++;
            p = p.getNext();
            }

    return count;
    }
    
   public T getFirst() {
    if (head == null) return null;
    return head.getData();
    }

    public void removeFirst() {
        if (head != null) {
            head = head.getNext();
    }
}
    public Node<T> getHead() {
        return head;
    }
   
}
