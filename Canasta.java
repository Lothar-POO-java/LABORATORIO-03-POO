package beans;

import java.util.ArrayList;

public class Canasta {
    private ArrayList<Articulo> articulos;

    public Canasta() {
        articulos = new ArrayList<>();
    }

    public void agregarArticulo(Articulo articulo) {
        articulos.add(articulo);
    }

    public double calcularTotalPagar() {
        double total = 0;
        for (Articulo a : articulos) {
            total += a.getTotalAjustado();
        }
        return total;
    }

    public void mostrarArticulos() {
        for (Articulo a : articulos) {
            System.out.println(a);
        }
    }
}
