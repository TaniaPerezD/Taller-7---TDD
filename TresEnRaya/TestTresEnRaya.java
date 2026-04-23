package TresEnRaya;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestTresEnRaya {

    @Test
    public void ponerPiezaValida() {
        TresEnRaya juego = new TresEnRaya();
        juego.jugar(0,0);
        assertEquals('X', juego.getPosicion(0,0));
    }

    @Test
    public void turnoInicialEsX() {
        TresEnRaya juego = new TresEnRaya();
        assertEquals('X', juego.siguienteJugador());
    }

    @Test
    public void ganaHorizontal() {
        TresEnRaya j = new TresEnRaya();
        j.jugar(0,0);
        j.jugar(1,0);
        j.jugar(0,1);
        j.jugar(1,1);
        j.jugar(0,2);
        assertEquals('X', j.ganador());
    }
}
