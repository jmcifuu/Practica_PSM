package pkg;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class AhorcadoTest {

    @Test
    void testPedirModoJuego() {
        Scanner sc1 = new Scanner("1\n");
        assertEquals("1", Ahorcado.pedirModoJuego(sc1));

        Scanner sc2 = new Scanner("3\nabc\n2\n");
        assertEquals("2", Ahorcado.pedirModoJuego(sc2));
    }

    @Test
    void testPedirPalabraRechazaNumero() {
        Scanner sc = new Scanner("PERRO1\ngato\n");
        String resultado = Ahorcado.pedirPalabraSecreta(sc, 1);
        assertEquals("GATO", resultado);
    }

    @Test
    void testEsPalabraValida() {
        assertTrue(Ahorcado.esPalabraValida("PERRO"));
        assertFalse(Ahorcado.esPalabraValida("PERRO1"));
        assertFalse(Ahorcado.esPalabraValida(""));
    }
    @Test
    void testEsLetraValida() {
        assertTrue(Ahorcado.esLetraValida('A'));
        assertTrue(Ahorcado.esLetraValida('Z'));
        assertFalse(Ahorcado.esLetraValida('5'));
        assertFalse(Ahorcado.esLetraValida('@'));
    }

    @Test
    void testYaUsada() {
        assertTrue(Ahorcado.yaUsada("A E I ", 'E'));
        assertFalse(Ahorcado.yaUsada("A E I ", 'O'));
        assertFalse(Ahorcado.yaUsada("", 'A'));
    }

    @Test
    void testJugarPartidaGanada() {
        Scanner sc = new Scanner("g\na\nt\no\n");
        boolean resultado = Ahorcado.jugarPartida("GATO", sc);
        assertTrue(resultado);
    }

    @Test
    void testJugarPartidaPerdida() {
        Scanner sc = new Scanner("Z\nX\nW\nQ\nK\nJ\n");
        boolean resultado = Ahorcado.jugarPartida("GATO", sc);
        assertFalse(resultado);
    }

    @Test
    void testJugarPartidaCincoFallosYGana() {
        Scanner sc = new Scanner("Z\nX\nW\nQ\nK\nG\nA\nT\nO\n");
        boolean resultado = Ahorcado.jugarPartida("GATO", sc);
        assertTrue(resultado);
    }

    @Test
    void testJugarPartidaLetraNoValidaNoGastaIntento() {
        Scanner sc = new Scanner("Z\nX\nW\nQ\nK\n5\nG\nA\nT\nO\n");
        boolean resultado = Ahorcado.jugarPartida("GATO", sc);
        assertTrue(resultado);
    }

    @Test
    void testJugarPartidaLetraRepetidaNoGastaIntento() {
        Scanner sc = new Scanner("Z\nZ\nZ\nZ\nZ\nZ\nZ\nG\nA\nT\nO\n");
        boolean resultado = Ahorcado.jugarPartida("GATO", sc);
        assertTrue(resultado);
    }
}
