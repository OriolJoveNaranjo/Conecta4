/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam2.grup2.game;

import dam2.grup2.entities.Board;
import dam2.grup2.entities.Player;
import dam2.grup2.entities.Move;
import dam2.grup2.logic.Minimax;
import dam2.grup2.logic.Score;

import java.util.List;
import java.util.Scanner;

/**
 * Representa a un jugador real o IA en la partida de Conecta 4.
 * Permite elegir un movimiento ya sea leyendo del teclado o usando Minimax.
 */
public class Usuari {
    private final String name;
    private final Player player;
    private final boolean ai;
    private final Minimax minimax;
    private final int aiDepth;
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Constructor para un jugador humano.
     *
     * @param name   Nombre del usuario
     * @param player Entidad Player asociada
     */
    public Usuari(String name, Player player) {
        this.name = name;
        this.player = player;
        this.ai = false;
        this.minimax = null;
        this.aiDepth = 0;
    }

    /**
     * Constructor para un jugador IA.
     *
     * @param name    Nombre de la IA
     * @param player  Entidad Player asociada
     * @param score   Heurística Score para evaluar tableros
     * @param aiDepth Profundidad máxima de búsqueda
     */
    public Usuari(String name, Player player, Score score, int aiDepth) {
        this.name = name;
        this.player = player;
        this.ai = true;
        this.minimax = new Minimax(score);
        this.aiDepth = aiDepth;
    }

    /**
     * Pide y devuelve la columna donde el usuario (humano o IA) quiere colocar ficha.
     *
     * @param board Estado actual del tablero
     * @return índice de columna válido [0..6]
     */
    public int chooseColumn(Board board) {
        if (ai) {
            Move move = minimax.getBestMove(board, aiDepth, player);
            System.out.printf("IA %s elige columna %d%n", name, move.getColumn());
            return move.getColumn();
        }

        List<Integer> valid = dam2.grup2.logic.GameRules.getValidMoves(board);
        int col;
        do {
            System.out.printf("%s (%c), elige columna %s: ",
                name, player.getSymbol(), valid);
            col = scanner.nextInt();
        } while (!valid.contains(col));
        return col;
    }

    public String getName() {
        return name;
    }

    public Player getPlayer() {
        return player;
    }

    public boolean isAI() {
        return ai;
    }
}
