package beans;

public class Articulo {
    private int id;
    private String descripcion;
    private double precioUnitario;
    private double descuento;
    private int cantidad;

    // Constructor
    public Articulo(int id, String descripcion, double precioUnitario, double descuento, int cantidad) {
        this.id = id;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
        this.descuento = descuento;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Método solicitado: calcular el total ajustado
    public double getTotalAjustado() {
        double total = precioUnitario * cantidad;
        double descuentoTotal = total * descuento;
        double totalAjustado = total - descuentoTotal;
        return totalAjustado;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + descripcion + 
               " (S/ " + precioUnitario + ", desc. " + (descuento * 100) + "%, cant. " + cantidad + ")";
    }
}
