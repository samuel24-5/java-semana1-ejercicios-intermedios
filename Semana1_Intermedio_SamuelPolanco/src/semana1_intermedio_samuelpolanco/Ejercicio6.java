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
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        
        System.out.println("=== ANALIZADOR DE NOTAS DE ESTUDIANTES ===");
        System.out.print("Ingrese la cantidad de estudiantes: ");
        int n = ingresar.nextInt();
        
        // Validar que N sea positivo
        if (n <= 0) {
            System.out.println("Error: La cantidad de estudiantes debe ser mayor a cero.");
        } else {
            double[] notas = new double[n];
            
            // Ingresar las notas
            System.out.println("\nIngrese las notas de los " + n + " estudiantes:");
            for (int i = 0; i < n; i++) {
                System.out.print("Nota del estudiante " + (i + 1) + ": ");
                double nota = ingresar.nextDouble();
                
                // Validar que la nota esté entre 0 y 100
                if (nota < 0 || nota > 100) {
                    System.out.println("Error: La nota debe estar entre 0 y 100. Intente nuevamente.");
                    i--; // Repetir esta iteración
                } else {
                    notas[i] = nota;
                }
            }
            
            // Calcular y mostrar resultados
            mostrarResultados(notas);
        }
        
        ingresar.close();
    }
    
    public static void mostrarResultados(double[] notas) {
        double promedio = calcularPromedio(notas);
        double notaMaxima = encontrarMaxima(notas);
        double notaMinima = encontrarMinima(notas);
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.printf("Promedio general: " + promedio);
        System.out.printf(" Nota más alta: " + notaMaxima);
        System.out.printf(" Nota más baja: " + notaMinima + "\n");
        
        // Mostrar todas las notas
        System.out.println("\nLista de notas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Estudiante %d: %.2f\n", (i + 1), notas[i]);
        }
        
        // Mostrar estudiantes con nota máxima y mínima
        mostrarExtremos(notas, notaMaxima, notaMinima);
    }
    
    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }
    
    public static double encontrarMaxima(double[] notas) {
        double maxima = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maxima) {
                maxima = notas[i];
            }
        }
        return maxima;
    }
    
    public static double encontrarMinima(double[] notas) {
        double minima = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < minima) {
                minima = notas[i];
            }
        }
        return minima;
    }
    
    public static int contarAprobados(double[] notas) {
        int count = 0;
        for (double nota : notas) {
            if (nota >= 60) {
                count++;
            }
        }
        return count;
    }
    
    public static void mostrarExtremos(double[] notas, double maxima, double minima) {
        System.out.println("\nEstudiantes con nota máxima (" + maxima + "):");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] == maxima) {
                System.out.println("  - Estudiante " + (i + 1));
            }
        }
        
        System.out.println("Estudiantes con nota mínima (" + minima + "):");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] == minima) {
                System.out.println("  - Estudiante " + (i + 1));
            }
        }
    }
}