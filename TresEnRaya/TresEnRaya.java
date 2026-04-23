package TresEnRaya;

public class TresEnRaya {

    private char[][] tablero = new char[3][3];
    private char jugadorActual = 'X';

    public void jugar(int fila, int columna) {
        if (fila < 0 || fila > 2) {
            throw new RuntimeException("Fila fuera de rango");
        }

        if (columna < 0 || columna > 2) {
            throw new RuntimeException("Columna fuera de rango");
        }

        if (tablero[fila][columna] != '\0') {
            throw new RuntimeException("Casilla ocupada");
        }

        tablero[fila][columna] = jugadorActual;

        if (jugadorActual == 'X') {
            jugadorActual = '+';
        } else {
            jugadorActual = 'X';
        }
    }

    public char siguienteJugador() {
        return jugadorActual;
    }

    public char ganador() {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] != '\0' &&
                tablero[i][0] == tablero[i][1] &&
                tablero[i][1] == tablero[i][2]) {
                return tablero[i][0];
            }
        }

        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] != '\0' &&
                tablero[0][j] == tablero[1][j] &&
                tablero[1][j] == tablero[2][j]) {
                return tablero[0][j];
            }
        }

        if (tablero[0][0] != '\0' &&
            tablero[0][0] == tablero[1][1] &&
            tablero[1][1] == tablero[2][2]) {
            return tablero[0][0];
        }

        if (tablero[0][2] != '\0' &&
            tablero[0][2] == tablero[1][1] &&
            tablero[1][1] == tablero[2][0]) {
            return tablero[0][2];
        }

        return ' ';
    }

    public char getPosicion(int fila, int columna) {
        return tablero[fila][columna];
    }
}