/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semana1_intermedio_samuelpolanco;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ottop
 */
public class Ejercicio8 {
        
    // Clase interna para representar un producto
    static class Producto {
        private String nombre;
        private double precio;
        private int cantidad;
        
        public Producto(String nombre, double precio, int cantidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }
        
        // Getters
        public String getNombre() {
            return nombre;
        }
        
        public double getPrecio() {
            return precio;
        }
        
        public int getCantidad() {
            return cantidad;
        }
        
        // Método para calcular el valor total del producto
        public double getValorTotal() {
            return precio * cantidad;
        }
        
        @Override
        public String toString() {
            return String.format("Nombre: %-15s | Precio: $%-8.2f | Cantidad: %-4d | Valor Total: $%.2f", 
                               nombre, precio, cantidad, getValorTotal());
        }
    }
    
    public static void main(String[] args) {
        Scanner ingresar = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion;
        
        System.out.println("=== SISTEMA DE INVENTARIO ===");
        
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            opcion = ingresar.nextInt();
            ingresar.nextLine(); // Limpiar el buffer
            
            switch (opcion) {
                case 1:
                    registrarProducto(ingresar, inventario);
                    break;
                case 2:
                    mostrarProductos(inventario);
                    break;
                case 3:
                    calcularValorTotalInventario(inventario);
                    break;
                case 4:
                    System.out.println("¡Gracias por usar el sistema! ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, seleccione una opción del 1 al 4.");
            }
            
            System.out.println(); // Línea en blanco para separar las operaciones
        } while (opcion != 4);
        
        ingresar.close();
    }
    
    // Método para mostrar el menú
    public static void mostrarMenu() {
        System.out.println("=== MENÚ PRINCIPAL ===");
        System.out.println("1. Registrar producto");
        System.out.println("2. Mostrar productos registrados");
        System.out.println("3. Calcular valor total del inventario");
        System.out.println("4. Salir");
    }
    
    // Método para registrar un nuevo producto
    public static void registrarProducto(Scanner scanner, ArrayList<Producto> inventario) {
        System.out.println("\n--- REGISTRAR NUEVO PRODUCTO ---");
        
        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Ingrese la cantidad en stock: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer
        
        // Validar que los valores sean positivos
        if (precio < 0 || cantidad < 0) {
            System.out.println("Error: El precio y la cantidad deben ser valores positivos.");
            return;
        }
        
        // Crear y agregar el nuevo producto al inventario
        Producto nuevoProducto = new Producto(nombre, precio, cantidad);
        inventario.add(nuevoProducto);
        
        System.out.println("¡Producto registrado exitosamente!");
    }
    
    // Método para mostrar todos los productos registrados
    public static void mostrarProductos(ArrayList<Producto> inventario) {
        System.out.println("\n--- PRODUCTOS REGISTRADOS ---");
        
        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
            return;
        }
        
        System.out.println("Total de productos: " + inventario.size());
        System.out.println("------------------------------------------------------------");
        
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println((i + 1) + ". " + inventario.get(i));
        }
    }
    
    // Método para calcular el valor total del inventario
    public static void calcularValorTotalInventario(ArrayList<Producto> inventario) {
        System.out.println("\n--- VALOR TOTAL DEL INVENTARIO ---");
        
        if (inventario.isEmpty()) {
            System.out.println("No hay productos en el inventario para calcular.");
            return;
        }
        
        double valorTotal = 0;
        
        for (Producto producto : inventario) {
            valorTotal += producto.getValorTotal();
        }
        
        System.out.printf("El valor total del inventario es: $%.2f%n", valorTotal);
        System.out.println("Número de productos en inventario: " + inventario.size());
    }
}
