import java.util.Scanner;

public class IMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double peso, altura, imc;

        System.out.print("Ingresa tu peso (kg): ");
        peso = sc.nextDouble();

        System.out.print("Ingresa tu altura (m): ");
        altura = sc.nextDouble();

        imc = peso / (altura * altura);

        System.out.println("Tu IMC es: " + imc);
    }
}