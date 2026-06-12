import java.util.Scanner;

public class Problema3 {

    public static void main(String[] args) {
        // Error inicial
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa temperatura en Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = celsius * 9.0 / 5.0 + 32;
        double kelvin     = celsius + 273.15;

        System.out.printf("Celsius:    %.2f °C%n", celsius);
        System.out.printf("Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Kelvin:     %.2f K%n",  kelvin);
    }
}
