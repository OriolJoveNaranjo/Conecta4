/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;


import entities.Board;
import entities.GameState;
import entities.Player;

/**
 * Clase que contiene las reglas del juego Conecta4.
 * No guarda estado, solo ofrece métodos estáticos para operar sobre GameState y Board.
 *
 * @author alber
 */

public class GameRules {
    
    /**
     * Verifica si se puede insertar una ficha en la columna indicada.
     * @param board tablero actual
     * @param column columna donde el jugador quiere insertar la ficha
     * @return true si hay al menos una celda libre en esa columna
     */
    public boolean isValidMove(Board board, int column) {
        // La columna debe estar dentro del rango válido
        if (column < 0 || column >= Board.COLUMNS) {
            return false;
        }

        // Si la celda superior (fila 5) de la columna está ocupada
        return board.getCell(Board.ROWS - 1, column).isEmpty();
    }
}
