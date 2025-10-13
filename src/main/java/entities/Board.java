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
    public final int MAX_COL = 7;
    public final int MAX_FILA = 6;
    public int[][] taulell = new int[MAX_FILA][MAX_COL];

    // Constructor: inicializa el tablero vacío
    public Board() {
        taulell = new int[MAX_FILA][MAX_COL];
        for (int f = 0; f < MAX_FILA; f++) {
            for (int c = 0; c < MAX_COL; c++) {
                taulell[f][c] = 0; // 0 = vacío
            }
        }
    }

    // Devuelve una copia profunda del tablero
    public Board copia() {
        Board copia = new Board();
        for (int f = 0; f < MAX_FILA; f++) {
            for (int c = 0; c < MAX_COL; c++) {
                copia.taulell[f][c] = this.taulell[f][c];
            }
        }
        return copia;
    }

    // Comprueba si una columna está llena (fila superior ocupada)
    public boolean columnaPlena(int col) {
        return taulell[MAX_FILA - 1][col] != 0;
    }

    // Coloca una ficha del jugador en la columna más baja disponible
    // jugador = 1 (X) o 2 (O)
    public boolean posarFicha(int col, int jugador) {
        for (int f = 0; f < MAX_FILA; f++) {
            if (taulell[f][col] == 0) {
                taulell[f][col] = jugador;
                return true;
            }
        }
        return false; // columna llena
    }

    // Método heurístico de ejemplo para Minimax
    public int score(int jugador) {
        // TODO: implementar tu propia heurística
        // Por ahora devuelve un valor aleatorio entre -10 y 10
        return (int) (Math.random() * 21) - 10;
    }

    // Devuelve el tablero para lectura
    public int[][] getTaulell() {
        return taulell;
    }

    // Método para mostrar el tablero en consola
    public void mostraTaulell() {
        System.out.println("           Col 0 | Col 1 | Col 2 | Col 3 | Col 4 | Col 5 | Col 6");
        System.out.println("           -------------------------------------------------------");
        for (int f = MAX_FILA - 1; f >= 0; f--) {
            System.out.print("Fila " + f + " |");
            for (int c = 0; c < MAX_COL; c++) {
                char simbol;
                switch (taulell[f][c]) {
                    case 1: simbol = 'X'; break;
                    case 2: simbol = 'O'; break;
                    default: simbol = '-'; break;
                }
                System.out.print("   " + simbol + "   |");
            }
            System.out.println();
            System.out.println("           -------------------------------------------------------");
        }
    }
}
