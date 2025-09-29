/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_samuelpolanco;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author ottop
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        int intentos = 0;
        int adivinanza;

        System.out.println("\n=== Juego de Adivinar el Número ===");
        System.out.println("Adivina el número entre 1 y 100. (Ingresa 0 para salir)");

        while (true) {
            System.out.print("Ingrese su adivinanza: ");
            try {
                adivinanza = ingresar.nextInt();
                intentos++;

                if (adivinanza == 0) {
                    System.out.println("Juego terminado. El número era: " + numeroSecreto);
                    break;
                }

                if (adivinanza < 1 || adivinanza > 100) {
                    System.out.println("Por favor, ingrese un número entre 1 y 100.");
                    intentos--; // No contar intentos inválidos
                    continue;
                }

                if (adivinanza > numeroSecreto) {
                    System.out.println("Demasiado alto.");
                } else if (adivinanza < numeroSecreto) {
                    System.out.println("Demasiado bajo.");
                } else {
                    System.out.println("¡Felicidades! Lo lograste en " + intentos + " intentos.");
                    break;
                }
            } catch (Exception e) {
                System.out.println("Error: Ingrese un número válido.");
                ingresar.nextLine();
            }
        }
    }
}