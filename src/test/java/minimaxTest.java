
import dam2.grup2.entities.Board;
import dam2.grup2.entities.Move;
import dam2.grup2.entities.Player;
import dam2.grup2.logic.Minimax;
import dam2.grup2.logic.Score;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author panie
 */
public class minimaxTest {
    @Test
    public void testChoosesWinningMove() {
        Board board = new Board();
        Player ai = new Player("IA", 'X');
        Player opponent = new Player("Humano", 'O');
        ai.setOpponent(opponent);
        opponent.setOpponent(ai);

        // IA tiene 3 en línea en columnas 0,1,2
        board.placeDisc(0, ai);
        board.placeDisc(1, ai);
        board.placeDisc(2, ai);

        Minimax minimax = new Minimax(new Score());
        Move bestMove = minimax.getBestMove(board, 3, ai);

        assertEquals(3, bestMove.getColumn(), "La IA debería completar la línea en columna 3");
    }

    @Test
    public void testBlocksOpponentWinningMove() {
        Board board = new Board();
        Player ai = new Player("IA", 'X');
        Player opponent = new Player("Humano", 'O');
        ai.setOpponent(opponent);
        opponent.setOpponent(ai);

        // Oponente tiene 3 en línea en columnas 0,1,2
        board.placeDisc(0, opponent);
        board.placeDisc(1, opponent);
        board.placeDisc(2, opponent);

        Minimax minimax = new Minimax(new Score());
        Move bestMove = minimax.getBestMove(board, 3, ai);

        assertEquals(3, bestMove.getColumn(), "La IA debería bloquear al oponente en columna 3");
    }

    @Test
    public void testPrefersCenterInNeutralBoard() {
        Board board = new Board();
        Player ai = new Player("IA", 'X');
        Player opponent = new Player("Humano", 'O');
        ai.setOpponent(opponent);
        opponent.setOpponent(ai);

        Minimax minimax = new Minimax(new Score());
        Move bestMove = minimax.getBestMove(board, 2, ai);

        assertEquals(3, bestMove.getColumn(), "La IA debería preferir el centro en tablero vacío");
    }

    @Test
    public void testHandlesFullBoardGracefully() {
        Board board = new Board();
        Player ai = new Player("IA", 'X');
        Player opponent = new Player("Humano", 'O');
        ai.setOpponent(opponent);
        opponent.setOpponent(ai);

        // Llenamos el tablero alternando fichas
        for (int col = 0; col < Board.COLUMNS; col++) {
            for (int row = 0; row < Board.ROWS; row++) {
                board.placeDisc(col, (row % 2 == 0) ? ai : opponent);
            }
        }

        Minimax minimax = new Minimax(new Score());
        Move bestMove = minimax.getBestMove(board, 2, ai);

        assertNull(bestMove, "No debería haber movimientos válidos en tablero lleno");
    }

    @Test
    public void testRespectsDepthLimit() {
        Board board = new Board();
        Player ai = new Player("IA", 'X');
        Player opponent = new Player("Humano", 'O');
        ai.setOpponent(opponent);
        opponent.setOpponent(ai);

        board.placeDisc(0, ai);
        board.placeDisc(1, opponent);
        board.placeDisc(2, ai);
        board.placeDisc(3, opponent);

        Minimax minimax = new Minimax(new Score());
        Move moveDepth1 = minimax.getBestMove(board, 1, ai);
        Move moveDepth3 = minimax.getBestMove(board, 3, ai);

        assertNotNull(moveDepth1);
        assertNotNull(moveDepth3);
        System.out.println("Movimiento con profundidad 1: " + moveDepth1.getColumn());
        System.out.println("Movimiento con profundidad 3: " + moveDepth3.getColumn());
    }
}
