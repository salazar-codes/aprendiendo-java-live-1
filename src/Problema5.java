import java.util.Scanner;

public class Problema5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese sus horas trabajadas: ");
        int horasTrabajadas = sc.nextInt();
        double TARIFA_HORA = 10.0;

        int horasExtras = 0;
        double sueldoBruto = 0.0;
        double sueldoNeto = 0.0;
        double sueldoExtra = 0.0;
        double sueldoNormal = 0.0;

        if(horasTrabajadas > 40){
            horasExtras = horasTrabajadas - 40;
            sueldoExtra = horasExtras * (TARIFA_HORA * 1.5);
            sueldoNormal = 40 * TARIFA_HORA;
            sueldoBruto = sueldoNormal + sueldoExtra;
        } else {
            sueldoBruto = 40 * TARIFA_HORA;
        }

        double descuento = 0.0;
        descuento = sueldoBruto * 0.08;
        sueldoNeto = sueldoBruto - descuento;

        System.out.println("Sueldo Base: " + (40 * TARIFA_HORA));
        System.out.println("Monto extra:" + sueldoExtra);

        System.out.println("Sueldo Bruto: " + sueldoBruto);
        System.out.println("Descuento AFP (8%): " + descuento);
        System.out.println("Sueldo Neto: " + sueldoNeto);
    }
}
