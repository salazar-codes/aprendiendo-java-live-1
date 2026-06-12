public class Problema2 {

    public static void main(String[] args) {
        // 1. Productos (nombre, precio, cantidad)
        String n1 = "Arroz";  double p1 = 2.50; int c1 = 3;
        String n2 = "Leche";  double p2 = 3.80; int c2 = 2;
        String n3 = "Pan";    double p3 = 1.20; int c3 = 5;

        // 2. Subtotales
        double sub1 = p1 * c1;
        double sub2 = p2 * c2;
        double sub3 = p3 * c3;

        double subtotal = sub1 + sub2 + sub3;
        double igv   = subtotal * 0.18;
        double total  = subtotal + igv;

        // 3. Ticket
        System.out.println("====== TICKET ======");
        System.out.printf("%-8s S/ %5.2f%n", n1, sub1);
        System.out.printf("%-8s S/ %5.2f%n", n2, sub2);
        System.out.printf("%-8s S/ %5.2f%n", n3, sub3);
        System.out.println("--------------------");
        System.out.printf("Subtotal  S/ %5.2f%n", subtotal);
        System.out.printf("IGV 18%%  S/ %5.2f%n", igv);
        System.out.printf("TOTAL     S/ %5.2f%n", total);
    }
}
