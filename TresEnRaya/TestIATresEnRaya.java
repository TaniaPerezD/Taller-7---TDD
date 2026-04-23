package TresEnRaya;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class TestIATresEnRaya {

    private IATresEnRaya game;

    @Before
    public void setUp() {
        game = new IATresEnRaya();
    }

    // --- PRUEBAS REQUERIMIENTO 1: COLOCACIÓN ---

    @Test(expected = IllegalArgumentException.class)
    public void placePiece_OutOfXBounds_ThrowsException() {
        game.placePiece(3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void placePiece_OutOfYBounds_ThrowsException() {
        game.placePiece(0, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void placePiece_OnOccupiedSpot_ThrowsException() {
        game.placePiece(0, 0);
        game.placePiece(0, 0); // Esto debería lanzar la excepción
    }

    // --- PRUEBAS REQUERIMIENTO 2: TURNOS ---

    @Test
    public void turn_FirstTurnIsX_ReturnsTrue() {
        assertEquals('X', game.getCurrentPlayer());
    }

    @Test
    public void turn_AlternatesToPlus_AfterX() {
        game.placePiece(0, 0);
        assertEquals('+', game.getCurrentPlayer());
    }

    @Test
    public void turn_AlternatesToX_AfterPlus() {
        game.placePiece(0, 0); // X
        game.placePiece(0, 1); // +
        assertEquals('X', game.getCurrentPlayer());
    }

    // --- PRUEBAS REQUERIMIENTO 3: VICTORIA ---

    @Test
    public void winner_NoWinnerInitially_ReturnsZero() {
        assertEquals(0, game.getWinner());
    }

    @Test
    public void winner_HorizontalLine_ReturnsWinner() {
        game.placePiece(0, 0); // X
        game.placePiece(1, 0); // +
        game.placePiece(0, 1); // X
        game.placePiece(1, 1); // +
        game.placePiece(0, 2); // X
        assertEquals('X', game.getWinner());
    }

    @Test
    public void winner_VerticalLine_ReturnsWinner() {
        game.placePiece(0, 0); // X
        game.placePiece(0, 1); // +
        game.placePiece(1, 0); // X
        game.placePiece(1, 1); // +
        game.placePiece(2, 0); // X
        assertEquals('X', game.getWinner());
    }

    @Test
    public void winner_DiagonalLine_ReturnsWinner() {
        game.placePiece(0, 0); // X
        game.placePiece(0, 1); // +
        game.placePiece(1, 1); // X
        game.placePiece(0, 2); // +
        game.placePiece(2, 2); // X
        assertEquals('X', game.getWinner());
    }
}