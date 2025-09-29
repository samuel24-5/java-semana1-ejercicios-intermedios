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
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        
        System.out.println("=== DETERMINAR SI UN NÚMERO ES PRIMO ===");
        System.out.print("Ingrese un número entero positivo: ");
        int numero = ingresar.nextInt();
        
        // Validar número sea positivo
        if (numero <= 0) {
            System.out.println("Error: Por favor ingrese un número entero positivo.");
        } else {
            // Si el número es primo
            boolean esPrimo = true;
            
            // Los números menores o iguales a 1 no son primos
            if (numero == 1) {
                esPrimo = false;
            } else {
                // Verificar divisibilidad desde 2 hasta la raíz cuadrada del número
                for (int i = 2; i <= Math.sqrt(numero); i++) {
                    if (numero % i == 0) {
                        esPrimo = false;
                        break;
                    }
                }
            }
            
            // Mostrar el resultado
            if (esPrimo) {
                System.out.println("El número " + numero + " ES PRIMO.");
            } else {
                System.out.println("El número " + numero + " NO ES PRIMO.");
            }
            
            // Mostrar divisores para mayor claridad
            System.out.print("Divisores de " + numero + ": ");
            for (int i = 1; i <= numero; i++) {
                if (numero % i == 0) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }
        
        ingresar.close();
    }
}