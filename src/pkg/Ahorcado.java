package pkg;

import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int puntosJugador1 = 0;
        int puntosJugador2 = 0;
        int partida = 1;

        System.out.println("--- JUEGO DEL AHORCADO (v1.1) - MODO 2 JUGADORES ---");

        while (puntosJugador1 < 3 && puntosJugador2 < 3) {
            System.out.println("\n==================================================");
            System.out.println("PARTIDA " + partida + " | Marcador: Jugador 1 [" + puntosJugador1 + "] - [" + puntosJugador2 + "] Jugador 2");

            int propone;
            int adivina;
            if (partida % 2 != 0) {
                propone = 1;
                adivina = 2;
            } else {
                propone = 2;
                adivina = 1;
            }

            System.out.println("Propone palabra: Jugador " + propone + " | Adivina: Jugador " + adivina);

            String palabra = pedirPalabraSecreta(sc, propone);
            limpiarPantalla();

            System.out.println("Jugador " + adivina + ", te toca adivinar la palabra!");
            boolean adivinado = jugarPartida(palabra, sc);

            if (adivinado) {
                System.out.println("Punto para el Jugador " + adivina + " por adivinar la palabra!");
                if (adivina == 1) {
                    puntosJugador1++;
                } else {
                    puntosJugador2++;
                }
            } else {
                System.out.println("Punto para el Jugador " + propone + " porque no han adivinado su palabra!");
                if (propone == 1) {
                    puntosJugador1++;
                } else {
                    puntosJugador2++;
                }
            }

            partida++;
        }

        System.out.println("\n==================================================");
        System.out.println("FIN DE LA COMPETICION (MEJOR DE 5)");
        System.out.println("Marcador final: Jugador 1 [" + puntosJugador1 + "] - [" + puntosJugador2 + "] Jugador 2");
        if (puntosJugador1 == 3) {
            System.out.println("GANADOR DE LA SERIE: JUGADOR 1!");
        } else {
            System.out.println("GANADOR DE LA SERIE: JUGADOR 2!");
        }

        sc.close();
    }

    public static String pedirPalabraSecreta(Scanner sc, int jugador) {
        String palabra = "";
        boolean valida = false;

        while (!valida) {
            System.out.print("Jugador " + jugador + ", escribe la palabra secreta (sin que mire el otro): ");
            palabra = sc.next().toUpperCase();

            if (esPalabraValida(palabra)) {
                valida = true;
            } else {
                System.out.println("La palabra solo puede tener letras. Intentalo de nuevo.");
            }
        }
        return palabra;
    }

    public static boolean esPalabraValida(String palabra) {
        if (palabra == null || palabra.length() == 0) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            if (!esLetraValida(palabra.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public static boolean jugarPartida(String palabra, Scanner sc) {
        char[] oculta = new char[palabra.length()];
        for (int i = 0; i < oculta.length; i++) {
            oculta[i] = '_';
        }

        int fallos = 0;
        int maxFallos = 6;
        boolean ganado = false;
        String letrasUsadas = "";

        while (fallos < maxFallos && !ganado) {
            dibujarAhorcado(fallos);

            System.out.print("Palabra: ");
            for (int i = 0; i < oculta.length; i++) {
                System.out.print(oculta[i] + " ");
            }
            System.out.println();
            System.out.println("Letras usadas: " + letrasUsadas);
            System.out.println("Te quedan " + (maxFallos - fallos) + " intentos.");

            System.out.print("Escribe una letra: ");
            String entrada = sc.next().toUpperCase();
            char letra = entrada.charAt(0);

            if (!esLetraValida(letra)) {
                System.out.println("Eso no es una letra valida. Prueba otra vez.");
            } else if (yaUsada(letrasUsadas, letra)) {
                System.out.println("Ya has usado esa letra! No pierdes intento, prueba con otra.");
            } else {
                letrasUsadas = letrasUsadas + letra + " ";

                boolean acierto = false;
                for (int i = 0; i < palabra.length(); i++) {
                    if (palabra.charAt(i) == letra) {
                        oculta[i] = letra;
                        acierto = true;
                    }
                }

                if (acierto) {
                    System.out.println("Bien, has acertado la letra!");
                } else {
                    fallos++;
                    System.out.println("Has fallado!");
                }

                ganado = true;
                for (int i = 0; i < oculta.length; i++) {
                    if (oculta[i] == '_') {
                        ganado = false;
                    }
                }
            }
        }

        dibujarAhorcado(fallos);
        if (ganado) {
            System.out.println("HAS GANADO! La palabra era: " + palabra);
        } else {
            System.out.println("HAS PERDIDO! Te has quedado sin intentos. La palabra era: " + palabra);
        }

        return ganado;
    }

    public static boolean esLetraValida(char letra) {
        if ((letra >= 'A' && letra <= 'Z') || letra == 'Ñ') {
            return true;
        } else {
            return false;
        }
    }

    public static boolean yaUsada(String letrasUsadas, char letra) {
        for (int i = 0; i < letrasUsadas.length(); i++) {
            if (letrasUsadas.charAt(i) == letra) {
                return true;
            }
        }
        return false;
    }

    public static void dibujarAhorcado(int fallos) {
        System.out.println(" +---+");
        System.out.println(" |   |");
        if (fallos == 0) {
            System.out.println("     |");
            System.out.println("     |");
            System.out.println("     |");
        } else if (fallos == 1) {
            System.out.println(" O   |");
            System.out.println("     |");
            System.out.println("     |");
        } else if (fallos == 2) {
            System.out.println(" O   |");
            System.out.println(" |   |");
            System.out.println("     |");
        } else if (fallos == 3) {
            System.out.println(" O   |");
            System.out.println("/|   |");
            System.out.println("     |");
        } else if (fallos == 4) {
            System.out.println(" O   |");
            System.out.println("/|\\  |");
            System.out.println("     |");
        } else if (fallos == 5) {
            System.out.println(" O   |");
            System.out.println("/|\\  |");
            System.out.println("/    |");
        } else {
            System.out.println(" O   |");
            System.out.println("/|\\  |");
            System.out.println("/ \\  |");
        }
        System.out.println("======");
    }
}

