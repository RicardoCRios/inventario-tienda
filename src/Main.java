public class Main {
    public static void main(String[] args) {
        Producto[] menu = {
            new Producto("Jugo de naranja", "Jugo", "Vaso 500 ml", 30),
            new Producto("Jugo de zanahoria", "Jugo", "Vaso 500 ml", 30),
            new Producto("Jugo de betabel", "Jugo", "Vaso 500 ml", 30),
            new Producto("Jugo combinado naranja-zanahoria", "Jugo", "Vaso 500 ml", 30),
            new Producto("Jugo combinado naranja-betabel", "Jugo", "Vaso 500 ml", 30),
            new Producto("Jugo combinado zanahoria-betabel", "Jugo", "Vaso 500 ml", 30),
            new Producto("Jugo combinado naranja-zanahoria-betabel", "Jugo", "Vaso 500 ml", 30),
            new Producto("Choco", "Choco", "Vaso 500 ml", 15)
        };

        for (Producto producto : menu) {
            producto.mostrar();
        }
    }
}