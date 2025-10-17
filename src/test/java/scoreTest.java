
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

}

