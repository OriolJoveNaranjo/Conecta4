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
    void testIsValidMove_ColumnOutOfRangeNegative() {
        assertFalse(GameRules.isValidMove(board, -1));
    }

    @Test
    void testIsValidMove_ColumnOutOfRangePositive() {
        assertFalse(GameRules.isValidMove(board, Board.COLUMNS));
    }

    @Test
    void testApplyMove_ValidMove() {
        GameRules.applyMove(board, 0, player1);
        
        // Verificar que la ficha se colocó en la posición correcta
        Cell cell = board.getCell(0, 0);
        assertFalse(cell.isEmpty());
        assertEquals(player1.getSymbol(), cell.getToken().getOwner().getSymbol());
    }
    

    @Test
    void testApplyMove_MultipleMovesSameColumn() {
        // Aplicar dos movimientos en la misma columna
        GameRules.applyMove(board, 0, player1);
        GameRules.applyMove(board, 0, player2);
        
        // Verificar que las fichas se apilan correctamente
        Cell cell1 = board.getCell(0, 0);
        Cell cell2 = board.getCell(1, 0);
        
        assertEquals(player1.getSymbol(), cell1.getToken().getOwner().getSymbol());
        assertEquals(player2.getSymbol(), cell2.getToken().getOwner().getSymbol());
    }
}
