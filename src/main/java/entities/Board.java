package entities;

import logic.Puntuacion;

/**
 * Representa el tablero del juego Conecta 4.
 * <p>
 * El tablero está compuesto por 6 filas y 7 columnas.  
 * Cada celda puede tener tres valores posibles:
 * <ul>
 *   <li><b>0</b> → celda vacía</li>
 *   <li><b>1</b> → ficha del jugador humano (X)</li>
 *   <li><b>2</b> → ficha de la IA (O)</li>
 * </ul>
 * Esta clase proporciona métodos para gestionar el estado del tablero,
 * colocar fichas, comprobar si una columna está llena, generar una copia 
 * del tablero y calcular un valor heurístico (score) del estado actual.
 * 
 * @author alber
 */
public class Board {
    
    /** Número máximo de columnas del tablero (7). */
    public static final int MAX_COL = 7;
    
    /** Número máximo de filas del tablero (6). */
    public static final int MAX_FILA = 6;
    
    /** Matriz que representa el tablero de juego. */
    public int[][] taulell = new int[MAX_FILA][MAX_COL];

    /**
     * Constructor por defecto.
     * <p>
     * Inicializa el tablero vacío, estableciendo todas las posiciones a 0.
     */
    public Board() {
        taulell = new int[MAX_FILA][MAX_COL];
        for (int f = 0; f < MAX_FILA; f++) {
            for (int c = 0; c < MAX_COL; c++) {
                taulell[f][c] = 0; // 0 = vacío
            }
        }
    }

    /**
     * Crea una copia profunda del tablero actual.
     * <p>
     * Esto permite trabajar con estados independientes sin modificar 
     * el tablero original (útil para algoritmos como Minimax).
     * 
     * @return una nueva instancia de {@code Board} con los mismos valores que el tablero actual.
     */
    public Board copia() {
        Board copia = new Board();
        for (int f = 0; f < MAX_FILA; f++) {
            for (int c = 0; c < MAX_COL; c++) {
                copia.taulell[f][c] = this.taulell[f][c];
            }
        }
        return copia;
    }

    /**
     * Comprueba si una columna está llena.
     * <p>
     * Una columna se considera llena si la celda superior (última fila) 
     * está ocupada por una ficha (no es 0).
     * 
     * @param col número de la columna a comprobar (0–6)
     * @return {@code true} si la columna está llena, {@code false} en caso contrario
     */
    public boolean columnaPlena(int col) {
        return taulell[MAX_FILA - 1][col] != 0;
    }

    /**
     * Coloca una ficha en la columna especificada.
     * <p>
     * La ficha caerá hasta la posición más baja disponible dentro de esa columna.
     * 
     * @param col número de la columna donde se colocará la ficha (0–6)
     * @param jugador identificador del jugador (1 = jugador humano, 2 = IA)
     * @return {@code true} si la ficha se colocó correctamente, {@code false} si la columna está llena
     */
    public boolean posarFicha(int col, int jugador) {
        for (int f = 0; f < MAX_FILA; f++) {
            if (taulell[f][col] == 0) {
                taulell[f][col] = jugador;
                return true;
            }
        }
        return false; // columna llena
    }

    /**
     * Calcula una puntuación heurística del tablero.
     * <p>
     * Este método se utiliza en algoritmos como Minimax para evaluar 
     * si una posición es favorable o desfavorable para un jugador.
     * <p>
     * Actualmente devuelve un valor aleatorio entre -10 y 10, pero debe ser 
     * implementado con una heurística real.
     * 
     * @param jugador jugador para el que se evalúa el tablero (1 o 2)
     * @return un valor entero representando la bondad del tablero
     */
    public int score(int jugador) {
        // TODO: implementar heurística real
        int valor = Puntuacion.score();
        return valor;
    }

    /**
     * Devuelve la matriz interna del tablero.
     * 
     * @return matriz bidimensional que representa el estado actual del tablero
     */
    public int[][] getTaulell() {
        return taulell;
    }

    /**
     * Muestra el tablero actual en consola en formato visual.
     * <p>
     * Las celdas vacías se representan con '-', las fichas del jugador con 'X'
     * y las fichas de la IA con 'O'.
     */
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
