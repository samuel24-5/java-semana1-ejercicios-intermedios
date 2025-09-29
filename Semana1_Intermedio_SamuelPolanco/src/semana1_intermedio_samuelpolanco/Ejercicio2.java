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
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        int opcion;
        
        System.out.println("=== CALCULADORA ===");
        
        do {
            // Mostrar menú
            System.out.println("\n--- MENÚ DE OPERACIONES ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia (x^y)");
            System.out.println("6. Raíz cuadrada");
            System.out.println("7. Salir");
            System.out.print("Seleccione una operación: ");
            
            opcion = ingresar.nextInt();
            
            switch (opcion) {
                case 1: // Suma
                    System.out.print("\nIngrese el primer número: ");
                    double num1Suma = ingresar.nextDouble();
                    System.out.print("Ingrese el segundo número: ");
                    double num2Suma = ingresar.nextDouble();
                    double resultadoSuma = num1Suma + num2Suma;
                    System.out.printf("Resultado: " + resultadoSuma + "\n");
                    break;
                    
                case 2: // Resta
                    System.out.print("\nIngrese el primer número: ");
                    double num1Resta = ingresar.nextDouble();
                    System.out.print("Ingrese el segundo número: ");
                    double num2Resta = ingresar.nextDouble();
                    double resultadoResta = num1Resta - num2Resta;
                    System.out.printf("Resultado: " + resultadoResta + "\n");
                    break;
                    
                case 3: // Multiplicación
                    System.out.print("\nIngrese el primer número: ");
                    double num1Mult = ingresar.nextDouble();
                    System.out.print("Ingrese el segundo número: ");
                    double num2Mult = ingresar.nextDouble();
                    double resultadoMult = num1Mult * num2Mult;
                    System.out.printf("Resultado: " + resultadoMult + "\n");
                    break;
                    
                case 4: // División
                    System.out.print("\nIngrese el dividendo: ");
                    double dividendo = ingresar.nextDouble();
                    System.out.print("Ingrese el divisor: ");
                    double divisor = ingresar.nextDouble();
                    
                    if (divisor != 0) {
                        double resultadoDivision = dividendo / divisor;
                        System.out.printf("Resultado: " + resultadoDivision + "\n");
                    } else {
                        System.out.println("Error: No se puede dividir entre cero.");
                    }
                    break;
                    
                case 5: // Potencia
                    System.out.print("\nIngrese la base: ");
                    double base = ingresar.nextDouble();
                    System.out.print("Ingrese el exponente: ");
                    double exponente = ingresar.nextDouble();
                    double resultadoPotencia = Math.pow(base, exponente);
                    System.out.printf("Resultado: " + resultadoPotencia + "\n");
                    break;
                    
                case 6: // Raíz cuadrada
                    System.out.print("\nIngrese el número: ");
                    double numeroRaiz = ingresar.nextDouble();
                    
                    if (numeroRaiz >= 0) {
                        double resultadoRaiz = Math.sqrt(numeroRaiz);
                        System.out.printf("Resultado: " + resultadoRaiz + "\n");
                    } else {
                        System.out.println("Error: No se puede calcular la raíz cuadrada de un número negativo.");
                    }
                    break;
                    
                case 7: // Salir
                    System.out.println("Adios");
                    break;
                    
                default:
                    System.out.println("\nOpción inválida. Por favor, seleccione una opción del 1 al 7.");
                    break;
            }
            
        } while (opcion != 7);
        
        ingresar.close();
    }
}
