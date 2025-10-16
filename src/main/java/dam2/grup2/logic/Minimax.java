/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam2.grup2.logic;

import dam2.grup2.entities.Board;
import dam2.grup2.entities.Move;
import dam2.grup2.entities.Player;
import java.util.List;
import logic.Score;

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
            logic.GameRules.applyMove(simulated, column, player);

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
        if (depth == 0 || logic.GameRules.isTerminalState(board, maximizingPlayer, currentPlayer)) {
            return score.score(board, maximizingPlayer);
        }

        List<Integer> validMoves = logic.GameRules.getValidMoves(board);

        if (validMoves.isEmpty()) {
            return score.score(board, maximizingPlayer);
        }

        int bestValue = maximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int column : validMoves) {
            Board simulated = board.copy();
            logic.GameRules.applyMove(simulated, column, currentPlayer);

            int value = minimax(simulated, depth - 1, !maximizing, maximizingPlayer, currentPlayer.getOpponent());

            if (maximizing) {
                bestValue = Math.max(bestValue, value);
            } else {
                bestValue = Math.min(bestValue, value);
            }
        }

        return bestValue;
    }
}