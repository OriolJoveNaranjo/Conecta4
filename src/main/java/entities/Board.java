/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author alber
 */

/**
 * Representa el tablero del juego Conecta4.
 * Está compuesto por 6 filas y 7 columnas.
 */
public class Board {

    /** Número total de filas del tablero */
    public static final int ROWS = 6;

    /** Número total de columnas del tablero */
    public static final int COLUMNS = 7;

    /** Matriz bidimensional con las celdas del tablero */
    private final Cell[][] cells;

    /**
     * Crea un tablero vacío.
     * Todas las celdas se inicializan con sus coordenadas.
     */
    public Board() {
        cells = new Cell[ROWS][COLUMNS];
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLUMNS; c++) {
                cells[r][c] = new Cell(r, c);
            }
        }
    }

    /**
     * Devuelve una celda del tablero.
     * @param row índice de fila
     * @param column índice de columna
     * @return la celda en las coordenadas indicadas
     */
    public Cell getCell(int row, int column) {
        return cells[row][column];
    }

    /**
     * Devuelve la matriz completa de celdas.
     * @return todas las celdas del tablero
     */
    public Cell[][] getCells() {
        return cells;
    }
}
