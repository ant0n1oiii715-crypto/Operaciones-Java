import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double base, altura, area;

        System.out.print("Ingresa la base: ");
        base = sc.nextDouble();

        System.out.print("Ingresa la altura: ");
        altura = sc.nextDouble();

        area = base * altura;

        System.out.println("El área del rectángulo es: " + area);
    }
}