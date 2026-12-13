package pkg;
import java.util.Random;

public class Ahorcado {
	
	public static void main(String[] args) {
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
        System.out.print("Palabra: ");
        for (int i = 0; i < oculta.length; i++) {
            System.out.print(oculta[i] + " ");
        }
        System.out.println();
    }

}
