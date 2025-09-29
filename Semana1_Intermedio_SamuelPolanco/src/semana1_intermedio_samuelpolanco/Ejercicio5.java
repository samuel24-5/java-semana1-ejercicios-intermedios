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
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        
        System.out.println("=== CALCULADORA DE FACTORIAL ===");
        System.out.print("Ingrese un número entero no negativo: ");
        int numero = ingresar.nextInt();
        
        // Validar que el número sea no negativo
        if (numero < 0) {
            System.out.println("Error: El factorial no está definido para números negativos.");
        } else {
            long factorial = calcularFactorial(numero);
            System.out.println(numero + "! = " + factorial);
            
            // Mostrar el proceso de cálculo
            mostrarProcesoFactorial(numero);
        }
        
        ingresar.close();
    }
    
    // Método iterativo para calcular factorial
    public static long calcularFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }
    
    // Método para mostrar el proceso de cálculo
    public static void mostrarProcesoFactorial(int n) {
        if (n == 0) {
            System.out.println("0! = 1 (por definición)");
            return;
        }
        
        System.out.print("Proceso: " + n + "! = ");
        for (int i = n; i >= 1; i--) {
            System.out.print(i);
            if (i > 1) {
                System.out.print(" × ");
            }
        }
        System.out.println(" = " + calcularFactorial(n));
    }
}