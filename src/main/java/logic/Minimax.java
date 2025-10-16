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
import java.util.List;

/**
 * Classe que implementa l'algorisme Minimax per al joc Conecta 4.
 */
public class Minimax {

    private final GameRules rules;
    private final Score score;

    public Minimax(GameRules rules, Score score) {
        this.rules = rules;
        this. score = score;
    }

    /**
     * Retorna la millor jugada disponible per al jugador donat,
     * utilitzant l'algorisme Minimax amb profunditat limitada.
     *
     * @param board Estat actual del tauler
     * @param depth Profunditat màxima de cerca
     * @param player Jugador per al qual es vol trobar la millor jugada (IA)
     * @return Move amb la millor jugada trobada
     */
    public Move getBestMove(Board board, int depth, Player player) {
        List<Move> moves = rules.getValidMoves(board);
        Move bestMove = null;
        int bestValue = Integer.MIN_VALUE;

        for (Move move : moves) {
            Board simulated = board.copy();
            rules.makeMove(simulated, move, player);
            int value = minimax(simulated, depth - 1, false, player, player.getOpponent());
            if (value > bestValue) {
                bestValue = value;
                bestMove = move;
            }
        }
        return bestMove;
    }

    /**
     * Implementació recursiva de Minimax.
     *
     * @param board Estat actual del tauler
     * @param depth Profunditat actual
     * @param maximizing Si és el torn del jugador IA (true) o del rival (false)
     * @param maximizingPlayer Jugador IA
     * @param currentPlayer Jugador que juga en aquest torn
     * @return Valor enter amb la puntuació de la millor jugada possible
     */
    private int minimax(Board board, int depth, boolean maximizing, Player maximizingPlayer, Player currentPlayer) {
        if (depth == 0 || rules.isGameOver(board)) {
            return score.score(board, maximizingPlayer);
        }

        List<Move> moves = rules.getValidMoves(board);
        if (moves.isEmpty()) {
            return score.score(board, maximizingPlayer);
        }

        int bestValue = maximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Move move : moves) {
            Board simulated = board.copy();
            rules.makeMove(simulated, move, currentPlayer);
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
