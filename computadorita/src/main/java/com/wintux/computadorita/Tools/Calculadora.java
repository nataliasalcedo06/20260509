package com.wintux.computadorita.Tools;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Calculadora {

    // Método principal: Convierte Infix a Postfix usando Shunting Yard
    public static String convertirApostfix(String infix) {
        Queue<Character> colaResultado = new LinkedList<>(); // FIFO para el resultado
        Stack<Character> pilaOperadores = new Stack<>();     // LIFO para operadores

        System.out.println("\n=== INICIANDO CONVERSIÓN ===");

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            System.out.println(">> Leyendo: '" + c + "'");

            if (Character.isLetterOrDigit(c)) {
                colaResultado.add(c);
            } else if (c == '(') {
                pilaOperadores.push(c);
            } else if (c == ')') {
                vaciarHastaParentesis(pilaOperadores, colaResultado);
            } else if (esOperador(c)) {
                procesarOperador(c, pilaOperadores, colaResultado);
            }

            System.out.println("   Pila: " + pilaOperadores);
            System.out.println("   Cola: " + colaResultado);
        }

        vaciarPilaEnCola(pilaOperadores, colaResultado);
        System.out.println("=== FIN DE CONVERSIÓN ===\n");

        return convertirColaAString(colaResultado);
    }

    // Método principal: Resuelve la expresión Postfix
    public static String resolverExpresionPostfix(String postfix) {
        Stack<Double> pilaNumeros = new Stack<>();

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (Character.isDigit(c)) {
                pilaNumeros.push((double) (c - '0')); // Convierte char a número
            } else if (esOperador(c)) {
                ejecutarOperacion(c, pilaNumeros);
            }
        }

        return pilaNumeros.isEmpty() ? "0" : String.valueOf(pilaNumeros.pop());
    }

    // Métodos auxiliares de las estructuras de datos
    private static boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private static int obtenerPrecedencia(char operador) {
        switch (operador) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
            default: return -1;
        }
    }

    private static void vaciarHastaParentesis(Stack<Character> pila, Queue<Character> cola) {
        while (!pila.isEmpty() && pila.peek() != '(') {
            cola.add(pila.pop());
        }
        if (!pila.isEmpty()) {
            pila.pop(); // Descarta el '('
        }
    }

    private static void procesarOperador(char operador, Stack<Character> pila, Queue<Character> cola) {
        while (!pila.isEmpty() && obtenerPrecedencia(operador) <= obtenerPrecedencia(pila.peek())) {
            cola.add(pila.pop());
        }
        pila.push(operador);
    }

    private static void vaciarPilaEnCola(Stack<Character> pila, Queue<Character> cola) {
        while (!pila.isEmpty()) {
            cola.add(pila.pop());
        }
    }

    private static String convertirColaAString(Queue<Character> cola) {
        StringBuilder sb = new StringBuilder();
        while (!cola.isEmpty()) {
            sb.append(cola.poll());
        }
        return sb.toString();
    }

    private static void ejecutarOperacion(char operador, Stack<Double> pila) {
        if (pila.size() < 2) return;

        double valor2 = pila.pop();
        double valor1 = pila.pop();
        double resultado = 0;

        switch (operador) {
            case '+': resultado = valor1 + valor2; break;
            case '-': resultado = valor1 - valor2; break;
            case '*': resultado = valor1 * valor2; break;
            case '/': resultado = valor1 / valor2; break;
            case '^': resultado = Math.pow(valor1, valor2); break;
        }
        pila.push(resultado);
    }
}