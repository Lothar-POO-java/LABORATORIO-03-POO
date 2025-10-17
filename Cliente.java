package beans;

public class Cliente {
    private int id;
    private String nombres;
    private String direccion;
    private String celular;
    private Canasta canasta;

    public Cliente(int id, String nombres, String direccion, String celular) {
        this.id = id;
        this.nombres = nombres;
        this.direccion = direccion;
        this.celular = celular;
        this.canasta = new Canasta();
    }

    public void agregarArticuloACanasta(Articulo a) {
        canasta.agregarArticulo(a);
    }

    public double calcularTotalPagar() {
        return canasta.calcularTotalPagar();
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nombres='" + nombres + '\'' +
                ", direccion='" + direccion + '\'' +
                ", celular='" + celular + '\'' +
                '}';
    }
}
