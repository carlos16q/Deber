package EjemploPila;

import java.util.Stack;

public class EjemploPila {

    public static void main(String[] args) {

        Stack<String> pila = new Stack<>();

        System.out.println("¿Esta vacia la pila? " + pila.isEmpty());

        pila.push("libro 1");
        pila.push("libro 2");
        pila.push("libro 3");

        System.out.println("El elemento en la cima: " + pila.peek());

        System.out.println("Elemento eliminado: " + pila.pop());
        System.out.println("Elemento eliminado: " + pila.pop());
    }
}



