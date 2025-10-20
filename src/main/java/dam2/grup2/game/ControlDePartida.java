/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam2.grup2.game;

import dam2.grup2.entities.Board;
import dam2.grup2.entities.Player;
import dam2.grup2.entities.Token;
import dam2.grup2.logic.GameRules;
import java.util.Scanner;

/**
 *
 * @author alber
 */
public class ControlDePartida {

    private final Board board;
    private final Player player1; // Humano
    private final Player player2; // IA
    private final Scanner scanner;
    
    
    /**
     * Constructor.
     * Inicializa el tablero y jugadores
     */
    public ControlDePartida() {
        board = new Board();

        // Creamos jugadores y asignamos oponentes
        player1 = new Player("Jugador 1", 'X');
        player2 = new Player("IA", 'O');
        player1.setOpponent(player2);
        player2.setOpponent(player1);

        scanner = new Scanner(System.in);
    }
    
    /**
    * Ejecuta la partida completa.
    */
    public void jugar() {
        Player currentPlayer = player1; // empieza el humano
        boolean partidaFinalizada = false;

        while (!partidaFinalizada) {
            board.printBoard();

            if (currentPlayer == player1) {
                // Turno del humano
                System.out.print("Introduce la columna (0-6) para colocar tu ficha: ");
                int col = scanner.nextInt();

                while (col < 0 || col >= Board.COLUMNS || !GameRules.isValidMove(board, col)) {
                    System.out.print("Columna inválida o llena. Prueba otra: ");
                    col = scanner.nextInt();
                }

                GameRules.applyMove(board, col, currentPlayer);
            } 


            //TODO IA


            // Comprobar si alguien ha ganado
            if (GameRules.checkWin(board, new Token(currentPlayer))) {
                board.printBoard();
                System.out.println("¡Ha ganado " + currentPlayer.getName() + "!");
                partidaFinalizada = true;
            } else if (GameRules.isBoardFull(board)) {
                board.printBoard();
                System.out.println("¡Empate! El tablero está lleno.");
                partidaFinalizada = true;
            } else {
                // Cambiar de turno
                currentPlayer = currentPlayer.getOpponent();
            }
        }
    }
}
