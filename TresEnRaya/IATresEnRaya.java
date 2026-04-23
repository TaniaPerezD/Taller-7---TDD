package TresEnRaya;

public class IATresEnRaya {
    private char[][] board = new char[3][3];
    private char currentPlayer = 'X';

    public void placePiece(int x, int y) {
        if (x < 0 || x > 2 || y < 0 || y > 2) {
            throw new IllegalArgumentException("Fuera de los límites del tablero");
        }
        if (board[x][y] != '\u0000') {
            throw new IllegalArgumentException("Casilla ocupada");
        }
        board[x][y] = currentPlayer;
        currentPlayer = (currentPlayer == 'X') ? '+' : 'X';
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public char getWinner() {
        // Comprobar filas, columnas y diagonales simplificado
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) return board[i][0];
            if (board[0][i] != 0 && board[0][i] == board[1][i] && board[1][i] == board[2][i]) return board[0][i];
        }
        if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) return board[0][0];
        if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) return board[0][2];
        return 0; // Sin ganador
    }
}