/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionproductospoo;

import java.util.Scanner;
import controlador.GestorProductos;
import modelo.Producto;

public class GestionProductosPOO {

   
   
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorProductos gestor = new GestorProductos();
        int opcion;

        do {
            System.out.println("\n--- Gestión de Productos ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // limpiar buffer
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    gestor.agregarProducto(new Producto(id, nombre, precio, stock));
                    break;
                case 2:
                    gestor.listarProductos();
                    break;
                case 3:
                    System.out.print("ID a buscar: ");
                    Producto p = gestor.buscarPorId(sc.nextInt());
                    System.out.println(p != null ? p : "Producto no encontrado.");
                    break;
                case 4:
                    System.out.print("ID a eliminar: ");
                    gestor.eliminarProducto(sc.nextInt());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
    }
    
