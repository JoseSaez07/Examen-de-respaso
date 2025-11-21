import java.util.Scanner;

public class CentroControlPorMetodos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        System.out.println("== CENTRO DE CONTROL");
        System.out.println("1.Mostrar saludo");
        System.out.println("2.Calcular descuento");
        System.out.println("3.Evaluar temperatura");
        int valor = sc.nextInt();
        switch (valor) {
            case 1 -> System.out.println("¡Hola a todos!");
            case 2 -> precioProducto(valor, numero, valor);
        }
    }

    public static void precioProducto(double descuento, double producto, double precioFinal) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el precio del producto en euros");
        producto = sc.nextDouble();
        double precioDescuento = producto * 10 / 100;
        System.out.println("Se aplico un descuento del 10%  " + precioDescuento + "%");
        precioFinal = producto - precioFinal;
        System.out.println("El precio final es " + precioFinal);
        sc.close();

    }

    public static String temperaturasGrados() {
    Scanner sc = new Scanner(System.in); 
}
