/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


import dam2.grup2.entities.Board;
import dam2.grup2.entities.Cell;
import dam2.grup2.entities.Player;
import dam2.grup2.entities.Token;
import dam2.grup2.logic.GameRules;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author alber
 */
public class GameRulesTest {
   
    private Board board;
    private Player player1;
    private Player player2;
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        board = new Board();
        player1 = new Player("Jugador1", 'X');
        player2 = new Player("Jugador2", 'O');
    }
    
    @AfterEach
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    @Test
    void testIsValidMove_ColumnValidAndEmpty() {
        // Columna 0 está vacía
        assertTrue(GameRules.isValidMove(board, 0));
    }
    
    @Test
    void testIsValidMove_ColumnValidButFull() {
        // Llenar completamente la columna 0
        for (int i = 0; i < Board.ROWS; i++) {
            GameRules.applyMove(board, 0, player1);
        }
        
        assertFalse(GameRules.isValidMove(board, 0));
    }
    
    @Test
    void checkWin(Board board, Token token) {
        
    }
}
