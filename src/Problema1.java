public class Problema1 {

    public static void main(String[] args) {

        // 1. Datos de entrada
        double total = 350.80;

        // 2. Calcular
        double propina10 = total * 0.10;
        double propina15 = total * 0.15;
        double propina20 = total * 0.20;

        // 3. Mostrar resultado
        System.out.println("Propina 10%: " + propina10);
        System.out.println("Total + 10%: " + (propina10 + total)); //Error al concatenar directamente sin paréntesis
        System.out.println("===========");
        System.out.println("Propina 15%: " + propina15);
        System.out.println("Propina 20%: " + propina20);

        System.out.printf("Propina 10%%: S/. %.2f%n", propina10);
    }
}
