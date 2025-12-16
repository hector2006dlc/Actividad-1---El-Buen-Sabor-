import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int limite;
        int contador = 0;

        float precioBase;
        int iva;
        float ivaMonto;
        float imcMonto;
        float precioFinal;

        float totalIVA = 0;
        float totalIMC = 0;
        float totalVentas = 0;

        System.out.print("Ingrese el límite máximo de productos: ");
        limite = sc.nextInt();
        sc.nextLine();

        while (contador < limite) {

            System.out.println("\nProducto " + (contador + 1));

            System.out.print("Nombre del producto: ");
            sc.nextLine();

            do {
                System.out.print("Precio base: ");
                precioBase = sc.nextFloat();
            } while (precioBase <= 0);

            do {
                System.out.print("¿Tiene IVA? (1 = sí, 0 = no): ");
                iva = sc.nextInt();
            } while (iva != 0 && iva != 1);

            if (iva == 1) {
                ivaMonto = precioBase * 0.12f;
            } else {
                ivaMonto = 0;
            }

            imcMonto = precioBase * 0.015f;
            precioFinal = precioBase + ivaMonto + imcMonto;

            System.out.println("Precio base: " + precioBase);
            System.out.println("IVA: " + ivaMonto);
            System.out.println("IMC: " + imcMonto);
            System.out.println("Precio final: " + precioFinal);

            totalIVA += ivaMonto;
            totalIMC += imcMonto;
            totalVentas += precioFinal;

            contador++;
        }

        System.out.println("\n=== RESUMEN DEL DÍA ===");
        System.out.println("Productos ingresados: " + contador);
        System.out.println("Total IVA: " + totalIVA);
        System.out.println("Total IMC: " + totalIMC);
        System.out.println("Total ventas: " + totalVentas);

        sc.close();
    }
}
