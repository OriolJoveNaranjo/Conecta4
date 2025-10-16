/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam2.grup2.entities;

import dam2.grup2.entities.Board;

/**
 *
 * @author alber
 */
public class GameState {

/**
 * Representa una partida de Conecta4.
 * Contiene referencias a los jugadores, el tablero y el turno actual.
 */
public class Game {

    /** Primer jugador (normalmente el humano) */
    private final Player player1;

    /** Segundo jugador (humano o IA) */
    private final Player player2;

    /** Jugador que tiene el turno actual */
    private Player currentTurn;

    /** Tablero asociado a la partida */
    private final Board board;

    /**
     * Crea una nueva partida con dos jugadores y un tablero vacío.
     * @param player1 primer jugador
     * @param player2 segundo jugador
     */
    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentTurn = player1; // Por defecto, comienza el jugador 1
        this.board = new Board();
    }

    /** @return el primer jugador */
    public Player getPlayer1() {
        return player1;
    }

    /** @return el segundo jugador */
    public Player getPlayer2() {
        return player2;
    }

    /** @return el jugador que tiene el turno actual */
    public Player getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Cambia el turno actual al jugador indicado.
     * @param currentTurn jugador al que se le asigna el turno
     */
    public void setCurrentTurn(Player currentTurn) {
        this.currentTurn = currentTurn;
    }

    /** @return el tablero de la partida */
    public Board getBoard() {
        return board;
    }
}

}
