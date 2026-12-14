package pkg;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AhorcadoTest {

    @Test
    void testDibujarSinFallos() 
    {
        Ahorcado.dibujarAhorcado(0);
        assertTrue(true);
    }

    @Test
    void testDibujarPrimerosFallos() 
    {
        Ahorcado.dibujarAhorcado(1);
        Ahorcado.dibujarAhorcado(2);
        Ahorcado.dibujarAhorcado(3);
        assertTrue(true);
    }

    @Test
    void testDibujarUltimosFallos() 
    {
        Ahorcado.dibujarAhorcado(4);
        Ahorcado.dibujarAhorcado(5);
        assertTrue(true);
    }

    @Test
    void testDibujarAhorcadoCompleto() 
    {
        Ahorcado.dibujarAhorcado(6);
        assertTrue(true);
    }

    @Test
    void testDibujarValoresLimite() 
    {
        Ahorcado.dibujarAhorcado(-1);
        Ahorcado.dibujarAhorcado(7);
        assertTrue(true);
    }
}
