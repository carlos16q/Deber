package javaapplication1;

import java.util.LinkedList;
import java.util.Queue;

public class EjemploCola {

    public static void main(String[] args) {

        // Crear una cola de tipo String
        Queue<String> cola = new LinkedList<>();

        System.out.println("Esta Vacia: " + cola.isEmpty());

        // Inserción de elementos (add)
        cola.add("Estudiante Juan");   // 1° en entrar
        cola.add("Estudiante Ana");    // 2° en entrar
        cola.add("Estudiante Pedro");  // 3° en entrar
        cola.add("Estudiante Maria");  // 4° en entrar
        cola.add("Estudiante Sebi");   // 5° en entrar

        System.out.println("Cola actual: " + cola);
        System.out.println("Primer elemento (peek): " + cola.peek());

        // Eliminación de elementos (poll)
        System.out.println("Elemento atendido: " + cola.poll());
        System.out.println("Elemento atendido: " + cola.poll());

        System.out.println("Cola después de atender: " + cola);
    }
}