public class Producto {
    private String nombre;
    private String categoria;
    private String presentacion;
    private double precio;
    private boolean disponible;

    public Producto(String nombre, String categoria, String presentacion, double precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.presentacion = presentacion;
        this.precio = precio;
        this.disponible = true;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void cambiarPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precio = nuevoPrecio;
        } else {
            System.out.println("Precio no valido: debe ser mayor que 0");
        }
    }

    public void mostrar() {
        System.out.printf("%s (%s) - %s - $%.2f%n", nombre, categoria, presentacion, precio);
    }
}