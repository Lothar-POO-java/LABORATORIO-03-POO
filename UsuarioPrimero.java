package beans;

import beans.Articulo;
import beans.Cliente;
import java.util.Scanner;

public class UsuarioPrimero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear 5 artículos
        Articulo[] articulos = {
            new Articulo(1, "Laptop HP", 3500, 10, 1),
            new Articulo(2, "Mouse inalámbrico", 50, 5, 2),
            new Articulo(3, "Teclado mecánico", 180, 8, 1),
            new Articulo(4, "Monitor 24 pulgadas", 700, 7, 1),
            new Articulo(5, "USB 128GB", 90, 0, 3)
        };

        // Crear un cliente con capacidad para 3 artículos
        Cliente cliente = new Cliente(1, "Juan Pérez", "Jr. Grau 123", "999888777", 3);

        System.out.println("Bienvenido, " + cliente);
        System.out.println("Lista de artículos disponibles:");
        for (Articulo a : articulos) {
            System.out.println(a);
        }

        // Cliente selecciona 3 artículos
        for (int i = 0; i < 3; i++) {
            System.out.print("Seleccione el número del artículo #" + (i + 1) + ": ");
            int opcion = sc.nextInt();
            cliente.listaArticulos[i] = articulos[opcion - 1];
        }

        // Calcular total a pagar
        double total = cliente.calcularTotalPagar();
        System.out.println("\nTotal a pagar por los artículos seleccionados: S/ " + total);
    }
}
