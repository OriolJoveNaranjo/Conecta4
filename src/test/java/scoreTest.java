
import dam2.grup2.entities.Board;
import dam2.grup2.entities.Player;
import dam2.grup2.entities.Token;
import dam2.grup2.logic.Score;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author panie
 */
public class scoreTest {
    @Test
    public void testSinglePlayerTokenGivesPositiveScore() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.placeDisc(3, player); // ✅ ficha 'X' en el centro

        Score score = new Score();
        int result = score.score(board, player);

        System.out.println("Score: " + result);
        board.printBoard();

        assertTrue(result > 0, "Una ficha del jugador debería dar puntuación positiva");
    }

    @Test
    public void testOpponentTokenGivesNegativeScore() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.placeDisc(0, opponent); // ✅ ficha 'O'
        board.placeDisc(1, opponent); // ✅ ficha 'O'

        Score score = new Score();
        int result = score.score(board, player);

        System.out.println("Score: " + result);
        board.printBoard();

        assertTrue(result < 0, "Dos fichas del oponente deberían dar puntuación negativa");
    }

    @Test
    public void testThreeInARowGivesHighScore() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.placeDisc(0, player);
        board.placeDisc(1, player);
        board.placeDisc(2, player);

        Score score = new Score();
        int result = score.score(board, player);

        System.out.println("Score: " + result);
        board.printBoard();

        assertTrue(result >= 100, "Tres fichas seguidas deberían dar puntuación alta");
    }

        @Test
       public void testFourInARowIsVictory() {
           Board board = new Board();
           Player player = new Player("Jugador X", 'X');
           Player opponent = new Player("Jugador O", 'O');
           player.setOpponent(opponent);
           opponent.setOpponent(player);

           // Colocamos manualmente las fichas en la fila 0
           for (int col = 0; col < 4; col++) {
               board.getCell(0, col).setToken(new Token(player));
           }

           Score score = new Score();
           int result = score.score(board, player);

           board.printBoard(); // Ver el estado del tablero
           System.out.println("Score calculado: " + result);

           assertTrue(result >= 10000 , "Cuatro en línea deberían dar puntuación de victoria sin excederse");
       }

    @Test
    public void testOpponentFourInARowIsDefeat() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.placeDisc(0, opponent);
        board.placeDisc(1, opponent);
        board.placeDisc(2, opponent);
        board.placeDisc(3, opponent);

        Score score = new Score();
        int result = score.score(board, player);

        System.out.println("Score: " + result);
        board.printBoard();

        assertTrue(result <= -10000, "Cuatro en línea del oponente deberían dar puntuación de derrota");
    }
    
    @Test
    public void testBlockedThreeInARowGivesNeutralScore() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.placeDisc(0, player);
        board.placeDisc(1, player);
        board.placeDisc(2, player);
        board.placeDisc(3, opponent); // bloquea la secuencia

        Score score = new Score();
        int result = score.score(board, player);

        board.printBoard();
        System.out.println("Score: " + result);

        assertTrue(result < 100, "Secuencia bloqueada no debería dar puntuación alta");
    }
    
    @Test
    public void testDiagonalVictoryDownRight() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.getCell(0, 0).setToken(new Token(player));
        board.getCell(1, 1).setToken(new Token(player));
        board.getCell(2, 2).setToken(new Token(player));
        board.getCell(3, 3).setToken(new Token(player));

        Score score = new Score();
        int result = score.score(board, player);

        board.printBoard();
        System.out.println("Score: " + result);

        assertTrue(result >= 10000, "Diagonal ↘ de 4 fichas debería dar puntuación de victoria");
    }
    @Test
    public void testDiagonalDefeatUpRight() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        board.getCell(3, 0).setToken(new Token(opponent));
        board.getCell(2, 1).setToken(new Token(opponent));
        board.getCell(1, 2).setToken(new Token(opponent));
        board.getCell(0, 3).setToken(new Token(opponent));

        Score score = new Score();
        int result = score.score(board, player);

        board.printBoard();
        System.out.println("Score: " + result);

        assertTrue(result <= -10000, "Diagonal ↙ del oponente debería dar puntuación de derrota");
    }
    @Test
    public void testEmptyBoardGivesZeroScore() {
        Board board = new Board();
        Player player = new Player("Jugador X", 'X');
        Player opponent = new Player("Jugador O", 'O');
        player.setOpponent(opponent);
        opponent.setOpponent(player);

        Score score = new Score();
        int result = score.score(board, player);

        board.printBoard();
        System.out.println("Score: " + result);

        assertEquals(0, result, "Tablero vacío debería dar puntuación neutra");
    }

}

