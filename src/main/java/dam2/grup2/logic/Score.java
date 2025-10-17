package dam2.grup2.logic;

import dam2.grup2.entities.Board;
import dam2.grup2.entities.Cell;
import dam2.grup2.entities.Player;
import dam2.grup2.entities.Token;

/**
 *
 * @author alber
 */

/**
 * Clase Score - Evalúa la "bondad" de un tablero de Conecta 4
 * para un jugador concreto.
 *
 * Escala orientativa de valores:
 * <ul>
 *     <li><b>+10000</b> → victoria del jugador.</li>
 *     <li><b>-10000</b> → victoria del oponente.</li>
 *     <li><b>+100 .. +10</b> → ventajas parciales (2 o 3 fichas seguidas).</li>
 *     <li><b>0</b> → situación neutra o equilibrada.</li>
 * </ul>
 *
 * Este sistema de puntuación se usa en el algoritmo Minimax.
 */
public class Score {
    private static final int FILAS = 6;
    private static final int COLUMNAS = 7;

    /**
     * Evalúa el tablero actual para un jugador.
     *
     * @param board Tablero del juego
     * @param jugador Jugador para el cual se evalúa el tablero
     * @return Valor entero positivo si el tablero es favorable, negativo si es desfavorable
     */
    public int score(Board board, Player jugador) {
        int puntuacionTotal = 0;
        char fichaJugador = jugador.getSymbol(); // Ejemplo: 'X' o 'O'
        char fichaOponente = jugador.getOpponent().getSymbol();

        // 1️⃣ Bonus por controlar el centro del tablero (columna 3)
        puntuacionTotal += controlCentro(board, fichaJugador);

        // 2️⃣ Analizar todas las direcciones posibles (horizontal, vertical y diagonales)
        for (int fila = 0; fila < FILAS; fila++) {
            for (int col = 0; col < COLUMNAS; col++) {
                // Horizontal →
                if (col + 3 < COLUMNAS) {
                    puntuacionTotal += evaluarVentana(board, fila, col, 0, 1, fichaJugador, fichaOponente);
                }
                // Vertical ↓
                if (fila + 3 < FILAS) {
                    puntuacionTotal += evaluarVentana(board, fila, col, 1, 0, fichaJugador, fichaOponente);
                }
                // Diagonal ↘
                if (fila + 3 < FILAS && col + 3 < COLUMNAS) {
                    puntuacionTotal += evaluarVentana(board, fila, col, 1, 1, fichaJugador, fichaOponente);
                }
                // Diagonal ↙
                if (fila - 3 >= 0 && col + 3 < COLUMNAS) {
                    puntuacionTotal += evaluarVentana(board, fila, col, -1, 1, fichaJugador, fichaOponente);
                }
            }
        }

        return puntuacionTotal;
    }

    /**
     * Evalúa una ventana (grupo de 4 casillas consecutivas) del tablero
     * y devuelve su puntuación según las fichas del jugador y del oponente.
     *
     * @param board Tablero
     * @param fila Fila inicial
     * @param col Columna inicial
     * @param dFila Incremento de fila (dirección)
     * @param dCol Incremento de columna (dirección)
     * @param fichaJugador Símbolo del jugador actual
     * @param fichaOponente Símbolo del jugador oponente
     * @return Puntuación de esa ventana concreta
     */
    private int evaluarVentana(Board board, int fila, int col, int dFila, int dCol, char fichaJugador, char fichaOponente) {
        int contadorJugador = 0;
        int contadorOponente = 0;

        // Recorre las 4 casillas de la ventana
        for (int i = 0; i < 4; i++) {
            Cell cell = board.getCell(fila + i * dFila, col + i * dCol);
            Token token = cell.getToken();

            // Si hay ficha, comprobamos de quién es
            if (token != null) {
                char symbol = token.getOwner().getSymbol();
                if (symbol == fichaJugador) contadorJugador++;
                else if (symbol == fichaOponente) contadorOponente++;
            }
        }

        // 3️⃣ Asignar puntuación según el patrón encontrado
        if (contadorJugador == 4) return 10000;      // victoria directa
        if (contadorOponente == 4) return -10000;    // derrota directa
        if (contadorJugador == 3 && contadorOponente == 0) return 100;   // ventaja clara
        if (contadorJugador == 2 && contadorOponente == 0) return 10;    // pequeña ventaja
        if (contadorOponente == 3 && contadorJugador == 0) return -100;  // amenaza fuerte del rival
        if (contadorOponente == 2 && contadorJugador == 0) return -10;   // amenaza leve del rival

        return 0; // situación neutra
    }

    /**
     * Calcula un bonus por el control de la columna central del tablero.
     * Esta columna permite más oportunidades de conectar 4 fichas.
     *
     * @param board Tablero actual
     * @param fichaJugador Ficha del jugador ('X' o 'O')
     * @return Puntuación adicional positiva por controlar el centro
     */
    private int controlCentro(Board board, char fichaJugador) {
        int columnaCentro = COLUMNAS / 2; // Columna 3 en un tablero 7x6
        int puntos = 0;

        for (int fila = 0; fila < FILAS; fila++) {
            Cell cell = board.getCell(fila, columnaCentro);
            Token token = cell.getToken();

            if (token != null && token.getOwner().getSymbol() == fichaJugador) {
                puntos += 5; // cada ficha en el centro da +5 puntos
            }
        }

        return puntos;
    }
}

