package beans;

import beans.*;

import java.util.Scanner;

public class UsuarioCanasta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Articulo[] articulos = {
            new Articulo(1, "Laptop Lenovo", 3200, 10, 1),
            new Articulo(2, "Mouse Logitech", 70, 5, 1),
            new Articulo(3, "Teclado inalámbrico", 150, 7, 1)
        };

        Cliente cliente = new Cliente(3, "Carlos Quispe", "Jr. Lima 789", "987654321");

        System.out.println("Bienvenido, " + cliente);
        System.out.println("Lista de artículos disponibles:");
        for (Articulo a : articulos) {
            System.out.println(a);
        }

        System.out.println("Seleccione 2 artículos:");
        for (int i = 0; i < 2; i++) {
            System.out.print("Número del artículo #" + (i + 1) + ": ");
            int opcion = sc.nextInt();
            cliente.agregarArticuloACanasta(articulos[opcion - 1]);
        }

        System.out.println("\nArtículos seleccionados:");
        cliente.calcularTotalPagar();
        System.out.println("Total a pagar: S/ " + cliente.calcularTotalPagar());
    }
}
