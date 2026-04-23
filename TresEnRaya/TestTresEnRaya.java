package TresEnRaya;

import org.junit.Test;
import static org.junit.Assert.*;

public class TestTresEnRaya {

    @Test
    public void ponerPiezaValida() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0);
        assertEquals('X', juego.getPosicion(0, 0));
    }

    @Test(expected = RuntimeException.class)
    public void filaFueraDeRango() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(3, 0);
    }

    @Test(expected = RuntimeException.class)
    public void columnaFueraDeRango() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 3);
    }

    @Test(expected = RuntimeException.class)
    public void casillaOcupada() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(1, 1);
        juego.jugar(1, 1);
    }

    @Test
    public void turnoInicialEsX() {
        TresEnRaya juego = new TresEnRaya();
        assertEquals('X', juego.siguienteJugador());
    }

    @Test
    public void despuesDeXJuegaMas() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0); // juega X
        assertEquals('+', juego.siguienteJugador());
    }

    @Test
    public void despuesDeMasJuegaX() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0); // X
        juego.jugar(0, 1); // +
        assertEquals('X', juego.siguienteJugador());
    }


    @Test
    public void noHayGanadorAlInicio() {
        TresEnRaya juego = new TresEnRaya();
        assertEquals(' ', juego.ganador());
    }

    @Test
    public void noHayGanadorSiNoCompletaLinea() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0); // X
        juego.jugar(1, 0); // +
        juego.jugar(0, 1); // X
        juego.jugar(1, 1); // +
        assertEquals(' ', juego.ganador());
    }

    @Test
    public void ganaHorizontal() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0); // X
        juego.jugar(1, 0); // +
        juego.jugar(0, 1); // X
        juego.jugar(1, 1); // +
        juego.jugar(0, 2); // X
        assertEquals('X', juego.ganador());
    }

    @Test
    public void ganaVertical() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0); // X
        juego.jugar(0, 1); // +
        juego.jugar(1, 0); // X
        juego.jugar(1, 1); // +
        juego.jugar(2, 0); // X
        assertEquals('X', juego.ganador());
    }

    @Test
    public void ganaDiagonalPrincipal() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0, 0); // X
        juego.jugar(0, 1); // +
        juego.jugar(1, 1); // X
        juego.jugar(0, 2); // +
        juego.jugar(2, 2); // X
        assertEquals('X', juego.ganador());
    }
}