import java.util.Scanner;

public class CalculadoraCompra {
    public static void main(String[] args) throws Exception {
        final double tasaImpuesto = 0.15; //15% de impuesto
        Scanner scanner = new Scanner(System.in);
        System.out.println("------CALCULADORA DE COMPRA-----");

        System.out.print("Ingrese el valor unitario: ");
        var precioUnitario = scanner.nextDouble(); //infiere double
        scanner.nextLine();

        System.out.print("Ingrese la cantidad: ");
        var cantidad = scanner.nextInt(); //infiere int
        scanner.nextLine();

        System.out.print("Ingrese la cantidad pagada por el cliente: ");
        var cantidadPagada = scanner.nextDouble(); //infiere double
        scanner.nextLine();

        var subtotal = precioUnitario * cantidad;
        var montoImpuesto = subtotal * tasaImpuesto;
        var totalCompra = subtotal + montoImpuesto;
        var cambio = cantidadPagada - totalCompra;

        System.out.println("\n---RESUMEN DE LA COMPRA---");// \n para un salto de línea

        //usamos %.2f para formatear a 2 decimales y %n para el salto de línea

        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Impuesto (%.0f%%): $%.2f%n", tasaImpuesto * 100, montoImpuesto); //mostrar tasa com porcentaje
        System.out.printf("Total de la compra: $%.2f%n", totalCompra);
        System.out.printf("Cantidad pagada: $%.2f%n", cantidadPagada);
        System.out.printf("Cambio: $%.2f%n", cambio);
        
        System.out.println("---------------------------------------------");

        System.out.println("¡gracias por su compra!");

        scanner.close();

             

    }
}
