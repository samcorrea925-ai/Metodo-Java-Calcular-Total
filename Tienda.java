public class Tienda {

    // Método que recibe dos parámetros
    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {

        double precio = 10;
        int cantidad = 3;

        // Llamar al método
        double resultado = calcularTotal(precio, cantidad);

        // Mostrar resultado
        System.out.println("El total de la compra es: " + resultado);
    }
}
