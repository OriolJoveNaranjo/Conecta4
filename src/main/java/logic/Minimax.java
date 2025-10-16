/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author alber
 */


import entities.Board;
import entities.Move;
import entities.Player;
import entities.Token;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que implementa el algoritmo Minimax para el juego Conecta 4.
 * Utiliza las reglas definidas en GameRules y la heurística de Score.
 *
 * @author alber
 */
public class Minimax {

    private final Score score;

    /**
     * Constructor del algoritmo Minimax.
     * @param score sistema de evaluación heurística del tablero.
     */
    public Minimax(Score score) {
        this.score = score;
    }

    /**
     * Retorna el mejor movimiento posible para el jugador dado.
     *
     * @param board estado actual del tablero.
     * @param depth profundidad máxima de búsqueda.
     * @param player jugador (IA) que realiza el movimiento.
     * @return el mejor movimiento encontrado.
     */
    public Move getBestMove(Board board, int depth, Player player) {
        List<Integer> validMoves = getValidMoves(board);
        Move bestMove = null;
        int bestValue = Integer.MIN_VALUE;

        for (int column : validMoves) {
            Board simulated = board.copy();
            GameRules.applyMove(simulated, column, player);

            int value = minimax(simulated, depth - 1, false, player, player.getOpponent());

            if (value > bestValue) {
                bestValue = value;
                bestMove = new Move(column);
            }
        }

        return bestMove;
    }

    /**
     * Función recursiva del algoritmo Minimax.
     *
     * @param board tablero actual.
     * @param depth profundidad restante.
     * @param maximizing indica si es turno de la IA (true) o del oponente (false).
     * @param maximizingPlayer jugador IA.
     * @param currentPlayer jugador actual.
     * @return valor heurístico del tablero.
     */
    private int minimax(Board board, int depth, boolean maximizing, Player maximizingPlayer, Player currentPlayer) {
        // Condiciones de final de juego
        if (depth == 0 || isTerminalState(board, maximizingPlayer, currentPlayer)) {
            return score.score(board, maximizingPlayer);
        }

        List<Integer> validMoves = getValidMoves(board);

        if (validMoves.isEmpty()) {
            return score.score(board, maximizingPlayer);
        }

        int bestValue = maximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int column : validMoves) {
            Board simulated = board.copy();
            GameRules.applyMove(simulated, column, currentPlayer);

            int value = minimax(simulated, depth - 1, !maximizing, maximizingPlayer, currentPlayer.getOpponent());

            if (maximizing) {
                bestValue = Math.max(bestValue, value);
            } else {
                bestValue = Math.min(bestValue, value);
            }
        }

        return bestValue;
    }

    /**
     * Genera una lista de columnas válidas donde se puede jugar.
     * 
     * @param board tablero actual
     * @return lista de índices de columna disponibles
     */
    private List<Integer> getValidMoves(Board board) {
        List<Integer> valid = new ArrayList<>();
        for (int c = 0; c < Board.COLUMNS; c++) {
            if (GameRules.isValidMove(board, c)) {
                valid.add(c);
            }
        }
        return valid;
    }

    /**
     * Comprueba si el tablero está en un estado terminal:
     * - Victoria de cualquier jugador.
     * - Empate (tablero lleno).
     *
     * @param board tablero actual
     * @param player1 jugador IA
     * @param player2 jugador oponente
     * @return true si el juego ha terminado
     */
    private boolean isTerminalState(Board board, Player player1, Player player2) {
        Token t1 = new Token(player1);
        Token t2 = new Token(player2);
        return GameRules.checkWin(board, t1) || GameRules.checkWin(board, t2) || GameRules.isBoardFull(board);
    }
}
