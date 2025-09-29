/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_samuelpolanco;

import java.util.Scanner;

/**
 *
 * @author ottop
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        
        System.out.println("=== SERIE FIBONACCI ===");
        System.out.print("Ingrese la cantidad de términos a mostrar: ");
        int n = ingresar.nextInt();
        
        // Validar que n sea positivo
        if (n <= 0) {
            System.out.println("Error: Por favor ingrese un número positivo mayor que cero.");
        } else {
            System.out.println("Los primeros " + n + " términos de la serie Fibonacci son:");
            generarFibonacci(n);
        }
        
        ingresar.close();
    }
    
    // Método para generar y mostrar la serie Fibonacci
    public static void generarFibonacci(int n) {
        if (n == 1) {
            System.out.println("0");
            return;
        }
        
        if (n == 2) {
            System.out.println("0, 1");
            return;
        }
        
        long a = 0; // Primer término
        long b = 1; // Segundo término
        
        System.out.print(a + ", " + b);
        
        // Generar los términos restantes
        for (int i = 3; i <= n; i++) {
            long c = a + b;
            System.out.print(", " + c);
            
            // Actualizar valores para siguiente iteración
            a = b;
            b = c;
        }
        System.out.println();
    }
}