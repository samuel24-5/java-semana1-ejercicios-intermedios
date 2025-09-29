/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_samuelpolanco;

/**
 *
 * @author ottop
 */
import java.util.Scanner;

public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        double saldo = 0.00;
        int opcion;

        System.out.println("=== CAJERO AUTOMÁTICO ===");

        do {
            // Menú
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = ingresar.nextInt();

            switch (opcion) {
                case 1: // Consultar saldo
                    System.out.printf("\nSu saldo actual es: " + saldo);
                    break;

                case 2: // Depositar dinero
                    System.out.print("\nIngrese la cantidad a depositar: $");
                    double deposito = ingresar.nextDouble();

                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.printf("Depósito exitoso. Nuevo saldo: " + saldo);
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a cero.");
                    }
                    break;

                case 3: // Retirar dinero
                    if (saldo == 0) {
                        System.out.println("\nNo puede retirar dinero. Su saldo actual es $0.00");
                        System.out.println("Realice un depósito primero.");
                        break;
                    }

                    System.out.print("\nIngrese la cantidad a retirar: $");
                    double retiro = ingresar.nextDouble();

                    if (retiro > 0) {
                        if (retiro <= saldo) {
                            saldo -= retiro;
                            System.out.printf("Retiro exitoso. Nuevo saldo: " + saldo);
                        } else {
                            System.out.println("Error: Fondos insuficientes.");
                            System.out.printf("Saldo disponible: " + saldo);
                        }
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor a cero.");
                    }
                    break;

                case 4: // Salir
                    System.out.println("Adios");
                    break;

                default:
                    System.out.println("\nOpción inválida. Por favor, seleccione una opción del 1 al 4.");
                    break;
            }

        } while (opcion != 4);

        ingresar.close();
    }
}
