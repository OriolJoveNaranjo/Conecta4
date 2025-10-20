
import dam2.grup2.entities.Board;
import dam2.grup2.entities.Move;
import dam2.grup2.entities.Player;
import dam2.grup2.entities.Token;
import dam2.grup2.logic.GameRules;
import dam2.grup2.logic.Minimax;
import dam2.grup2.logic.Score;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author panie
 */
public class minimaxTest {   
        private Board board;
        private Player playerX;
        private Player playerO;
        private Score score;
        private Minimax minimax;

        @BeforeEach
        void setUp() {
            board = new Board();
            playerX = new Player('X');
            playerO = new Player('O');
            playerX.setOpponent(playerO);
            playerO.setOpponent(playerX);
            score = new Score();
            minimax = new Minimax(score);
        }

        /** ---------------- TEST MOVIMIENTO VÁLIDO ---------------- */
        @Test
        void testBestMoveIsValid() {
            Move move = minimax.getBestMove(board, 3, playerX);
            List<Integer> validMoves = GameRules.getValidMoves(board);
            assertTrue(validMoves.contains(move.getColumn()), "El movimiento elegido debe ser válido");
        }

        /** ---------------- TEST VICTORIA INMEDIATA ---------------- */
        @Test
        void testBestMoveLeadsToVictory() {
            // Colocamos 3 fichas en fila 0
            board.getCell(0, 0).setToken(new Token(playerX));
            board.getCell(0, 1).setToken(new Token(playerX));
            board.getCell(0, 2).setToken(new Token(playerX));

            // El movimiento correcto es colocar en columna 3 para ganar
            Move move = minimax.getBestMove(board, 3, playerX);
            assertEquals(3, move.getColumn(), "El Minimax debería elegir la columna que da victoria inmediata");
        }

        /** ---------------- TEST EVITAR DERROTA INMEDIATA ---------------- */
        @Test
        void testBestMoveBlocksOpponentVictory() {
            // Oponente tiene 3 fichas en fila 0
            board.getCell(0, 0).setToken(new Token(playerO));
            board.getCell(0, 1).setToken(new Token(playerO));
            board.getCell(0, 2).setToken(new Token(playerO));

            // Minimax debe bloquear en columna 3
            Move move = minimax.getBestMove(board, 3, playerX);
            assertEquals(3, move.getColumn(), "El Minimax debería bloquear la victoria del oponente");
        }

        /** ---------------- TEST PROFUNDIDAD LIMITADA ---------------- */
        @Test
        void testBestMoveWithDepth1() {
            Move move = minimax.getBestMove(board, 1, playerX);
            assertNotNull(move, "Debe devolver un movimiento incluso con profundidad 1");
        }

        /** ---------------- TEST MOVIMIENTO EN TABLERO LLENO ---------------- */
        @Test
        void testBestMoveOnFullColumn() {
            // Llenamos columna 0
            for (int row = 0; row < 6; row++) {
                board.getCell(row, 0).setToken(new Token(playerX));
            }
            Move move = minimax.getBestMove(board, 3, playerX);
            assertNotEquals(0, move.getColumn(), "No debe elegir columna llena");
        }
            private void printTestHeader(String testName) {
        System.out.println("\n=== " + testName + " ===");
    }

    private void printBoardWithMove(Board board, Move move, Player player) {
        System.out.println("Tablero antes del movimiento:");
        board.printBoard();
        if (move != null) {
            System.out.println("IA elige columna: " + move.getColumn());
            board.placeDisc(move.getColumn(), player);
            System.out.println("Tablero después del movimiento:");
            board.printBoard();
        } else {
            System.out.println("No hay movimiento válido disponible.");
        }
    }
}
