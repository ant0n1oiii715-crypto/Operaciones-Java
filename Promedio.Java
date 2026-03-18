import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1, num2, num3, promedio;

        System.out.print("Ingresa el primer número: ");
        num1 = sc.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        num2 = sc.nextDouble();

        System.out.print("Ingresa el tercer número: ");
        num3 = sc.nextDouble();

        promedio = (num1 + num2 + num3) / 3;

        System.out.println("El promedio es: " + promedio);
    }
}