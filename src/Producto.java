public class Producto {
    String nombre;
    String categoria;
    String presentacion;
    double precio;
    boolean disponible;

    public Producto(String nombre, String categoria, String presentacion, double precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.presentacion = presentacion;
        this.precio = precio;
        this.disponible = true;
    }

    public void mostrar() {
        System.out.printf("%s (%s) - %s - $%.2f%n", nombre, categoria, presentacion, precio);
    }
}