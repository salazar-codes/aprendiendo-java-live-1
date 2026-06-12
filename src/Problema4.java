import java.util.Scanner;

public class Problema4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa tu nota (0-20):");
        int nota = sc.nextInt();
        System.out.println("Nota ingresada: " + nota);

        boolean aprueba = false;
        String letra = "";
        String mensaje = "";

        if(nota >= 18){
            aprueba = true;
            letra = "A";
            mensaje = "Excelente";
        } else if (nota >= 15){
            aprueba = true;
            letra = "B";
            mensaje = "Bueno";
        } else if (nota >= 13){
            aprueba = true;
            letra = "C";
            mensaje = "Regular";
        } else if (nota >= 11){
            aprueba = true;
            letra = "D";
            mensaje = "Suficiente";
        } else {
            aprueba = false;
            letra = "F";
            mensaje = "Insuficiente";
        }

        System.out.println("Letra: " + letra);
        System.out.println("Mensaje: " + mensaje);
    }
}
