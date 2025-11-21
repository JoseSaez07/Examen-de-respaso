import java.util.Scanner;

public class CalculoDeAnosDeJubilaion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.print("Introduce tu edad actual:");
        int edadActual = sc.nextInt();
        System.err.print("Introduce la edad de jubilación:");
        int edadJubilacion = sc.nextInt();
        sc.nextLine();
        int jubilacion = edadJubilacion - edadActual;
        System.out.println("Faltan " + jubilacion + " años para tu jubilación");
        sc.close();
        if (edadActual >= edadJubilacion) {
            System.out.println("Ya ha alcanzado la jubilación");
        } else {
            System.out.println("No la has alcanzado");
        }
    }
}
