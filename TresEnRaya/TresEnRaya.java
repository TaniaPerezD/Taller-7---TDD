package TresEnRaya;
public class TresEnRaya {

    private char[][] tablero = new char[3][3];
    private char jugadorActual;

    public void jugar(int fila, int columna) {

        // requerimiento Una pieza puede estar colocada en un espacio de un tablero 3x3
        if (fila < 0 || fila > 2) throw new RuntimeException("Fila fuera de rango"); //prueba 1: eje x o fila fuera de rango
        if (columna < 0 || columna > 2) throw new RuntimeException("Columna fuera de rango"); //prueba 2: eje y o columna fuera de rango
        if (tablero[fila][columna] != ' ') throw new RuntimeException("Casilla ocupada"); //prueba 3: casilla ya ocupada

        char jugador = siguienteJugador(); //prueba 4: turno del jugador correcto
        tablero[fila][columna] = jugador; //prueba 5: pieza colocada correctamente
        jugadorActual = jugador; //prueba 6: jugador actual actualizado correctamente
    
    }

    public char siguienteJugador() {
        if (jugadorActual == ' '){
            return 'X';
        } else if (jugadorActual == 'X') {
            return '+';
        } else {
            return 'X';
        }
    }

    public char ganador() {
       for (int i = 0; i < 3; i++) {
            if (tablero[i][0] != '\0' && tablero[i][0] == tablero[i][1] && tablero[i][1] == tablero[i][2])
                return tablero[i][0];
        }
        for (int j = 0; j < 3; j++) {
            if (tablero[0][j] != '\0' && tablero[0][j] == tablero[1][j] && tablero[1][j] == tablero[2][j])
                return tablero[0][j];
        }
        if (tablero[0][0] != '\0' && tablero[0][0] == tablero[1][1] && tablero[1][1] == tablero[2][2])
            return tablero[0][0];

        if (tablero[0][2] != '\0' && tablero[0][2] == tablero[1][1] && tablero[1][1] == tablero[2][0])
            return tablero[0][2];

        return ' ';

    }

    public char getPosicion(int fila, int columna) {
        return tablero[fila][columna];
    }
    
}