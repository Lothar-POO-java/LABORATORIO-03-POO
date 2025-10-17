package beans;

import beans.Articulo;
import beans.Cliente;
import java.util.Scanner;

public class UsuarioSegundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Articulo[] articulos = {
            new Articulo(1, "Tablet Samsung", 1200, 10, 1),
            new Articulo(2, "Audífonos Bluetooth", 150, 5, 1),
            new Articulo(3, "Smartwatch", 300, 12, 1)
        };

        Cliente cliente = new Cliente(2, "María López", "Av. Independencia 456", "988777666", 2);

        System.out.println("Bienvenido, " + cliente);
        System.out.println("Lista de artículos disponibles:");
        for (Articulo a : articulos) {
            System.out.println(a);
        }

        for (int i = 0; i < 2; i++) {
            System.out.print("Seleccione el número del artículo #" + (i + 1) + ": ");
            int opcion = sc.nextInt();
            cliente.listaArticulos[i] = articulos[opcion - 1];
        }

        double total = cliente.calcularTotalPagar();
        System.out.println("\nTotal a pagar por los artículos seleccionados: S/ " + total);
    }
}
