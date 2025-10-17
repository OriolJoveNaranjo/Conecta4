package dam2.grup2.entities;


/**
 * @author alber
 */

public class Board {
    public static int ROWS = 6;
    public static int COLUMNS = 7;
    private final char[][] board;

    public Board() {
        board = new char[ROWS][COLUMNS];
        // Inicializar todas las celdas vacías
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                board[i][j] = ' '; // espacio vacío
            }
        }
    }

    // Devuelve el contenido de una celda específica
    public char getCell(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLUMNS) {
            throw new IndexOutOfBoundsException("Posición fuera del tablero");
        }
        return board[row][col];
    }

    // Coloca una ficha en una columna (como en el juego Conecta 4)
    public boolean placeDisc(int col, char symbol) {
        if (col < 0 || col >= COLUMNS) return false;

        // Buscar la primera fila libre desde abajo hacia arriba
        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][col] == ' ') {
                board[row][col] = symbol;
                return true;
            }
        }
        return false; // columna llena
    }

    // Imprime el tablero en la consola (opcional, para pruebas)
    public void printBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.print("|" + board[i][j]);
            }
            System.out.println("|");
        }
        System.out.println("---------------------");
    }    
    /**
     * Crea y devuelve una copia profunda (deep copy) del tablero actual.
     * Esto permite clonar el estado del tablero sin afectar el original.
     *
     * @return Un nuevo objeto Board con el mismo contenido.
     */
    public Board copy() {
        Board newBoard = new Board(); // nuevo tablero vacío
        // Copiar cada celda del tablero actual al nuevo
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                newBoard.board[i][j] = this.board[i][j];
            }
        }
        return newBoard;
    }
}
