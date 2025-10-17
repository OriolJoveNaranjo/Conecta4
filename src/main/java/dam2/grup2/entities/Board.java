package dam2.grup2.entities;


/**
 * @author alber
 */

public class Board {
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private final char[][] board;

    public Board() {
        board = new char[FILAS][COLUMNAS];
        // Inicializar todas las celdas vacías
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                board[i][j] = ' '; // espacio vacío
            }
        }
    }

    // Devuelve el contenido de una celda
    public char getCell(int fila, int col) {
        if (fila < 0 || fila >= FILAS || col < 0 || col >= COLUMNAS) {
            throw new IndexOutOfBoundsException("Posición fuera del tablero");
        }
        return board[fila][col];
    }

    // Coloca una ficha en una columna (como en Conecta 4)
    public boolean placeDisc(int col, char symbol) {
        if (col < 0 || col >= COLUMNAS) return false;

        // Buscar la primera fila libre desde abajo
        for (int fila = FILAS - 1; fila >= 0; fila--) {
            if (board[fila][col] == ' ') {
                board[fila][col] = symbol;
                return true;
            }
        }
        return false; // columna llena
    }

    // Imprime el tablero (opcional, para pruebas)
    public void printBoard() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print("|" + board[i][j]);
            }
            System.out.println("|");
        }
        System.out.println("---------------------");
    }
}
