package pkg;
import java.util.Random;
import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] palabras = {
            "PERRO", "GATO", "CASA", "COCHE", "LIBRO",
            "MESA", "SILLA", "PLAYA", "FUTBOL", "MUSICA"
        };

        String palabra = palabras[rand.nextInt(palabras.length)];
        char[] oculta = new char[palabra.length()];

        for (int i = 0; i < oculta.length; i++) {
            oculta[i] = '_';
        }

        System.out.println("--- JUEGO DEL AHORCADO ---");

        while (true) {
            System.out.print("Palabra: ");
            for (int i = 0; i < oculta.length; i++) {
                System.out.print(oculta[i] + " ");
            }
            System.out.println();

            System.out.print("Escribe una letra: ");
            String entrada = sc.next();
            char letra = entrada.charAt(0);

            boolean acierto = false;
            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra) {
                    oculta[i] = letra;
                    acierto = true;
                }
            }

            if (acierto) {
                System.out.println("Has acertado la letra!");
            } else {
                System.out.println("Has fallado!");
            }
        }
    }
}
