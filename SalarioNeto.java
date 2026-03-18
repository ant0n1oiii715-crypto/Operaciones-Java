import java.util.Scanner;

public class SalarioNeto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salarioBruto, porcentajeImpuestos, deducciones;
        double impuesto, salarioNeto;

        System.out.print("Ingresa el salario bruto mensual: ");
        salarioBruto = sc.nextDouble();

        System.out.print("Ingresa el porcentaje de impuestos (%): ");
        porcentajeImpuestos = sc.nextDouble();

        System.out.print("Ingresa las deducciones adicionales: ");
        deducciones = sc.nextDouble();

        impuesto = salarioBruto * (porcentajeImpuestos / 100);
        salarioNeto = salarioBruto - impuesto - deducciones;

        System.out.println("El impuesto es: " + impuesto);
        System.out.println("El salario neto es: " + salarioNeto);
    }
}