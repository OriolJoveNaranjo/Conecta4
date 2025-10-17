/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam2.grup2.logic;

import dam2.grup2.entities.Board;
import dam2.grup2.entities.Node;

/**
 *
 * @author alber
 */
public class TreeBuilder {

    // Nivel máximo del árbol
    private static final int LVL_MAX = 4;

    // Genera el árbol completo desde la raíz
    public static Node treeGenerator(Node root) {
        childGenerator(root, 0, root.getJugador()); // empezamos desde nivel 0
        return root;
    }

    // Genera los hijos recursivamente hasta el nivel máximo
    private static void childGenerator(Node root, int level, int currentPlayer) {
        //Caso base: si llegamos al nivel máximo, no generar más hijos
        if (level >= LVL_MAX) {
            return;
        }

        int nextPlayer = (currentPlayer == 1) ? 2 : 1; // alternamos jugador

        // Recorremos todas las columnas posibles
        for (int col = 0; col < Board.MAX_COL; col++) {
            if (!root.getEstat().columnaPlena(col)) {
                Board nouTauler = root.getEstat().copia();
                nouTauler.putToken(col, currentPlayer);

                Node fill = new Node(nouTauler, currentPlayer, col);
                fill.setValor(nouTauler.score(currentPlayer));

                root.addFill(fill);

                // Llamada recursiva incrementando el nivel
                childGenerator(fill, level + 1, nextPlayer);
            }
        }
    }

    /**
     * Muestra el árbol de jugadas por consola
     */
    public static void mostraArbre(Node node, int nivell) {
        String espai = "  ".repeat(nivell);

        System.out.println(espai + "Nivell " + nivell
                + " | Jugador: " + (node.getJugador() == 1 ? "X" : "O")
                + " | Columna: " + node.getColumna()
                + " | Score: " + node.getValor());

        for (Node fill : node.getFills()) {
            mostraArbre(fill, nivell + 1);
        }
    }
}
