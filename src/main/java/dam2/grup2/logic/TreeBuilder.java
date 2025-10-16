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
    private static final int NIVELL_MAXIM = 4;

    // Genera el árbol completo desde la raíz
    public static Node generaArbol(Node raiz) {
        generaFills(raiz, 0, raiz.getJugador()); // empezamos desde nivel 0
        return raiz;
    }

    // Genera los hijos recursivamente hasta el nivel máximo
    private static void generaFills(Node node, int nivell, int jugadorActual) {
        //Caso base: si llegamos al nivel máximo, no generar más hijos
        if (nivell >= NIVELL_MAXIM) {
            return;
        }

        int seguentJugador = (jugadorActual == 1) ? 2 : 1; // alternamos jugador

        // Recorremos todas las columnas posibles
        for (int col = 0; col < Board.MAX_COL; col++) {
            if (!node.getEstat().columnaPlena(col)) {
                Board nouTauler = node.getEstat().copia();
                nouTauler.posarFicha(col, jugadorActual);

                Node fill = new Node(nouTauler, jugadorActual, col);
                fill.setValor(nouTauler.score(jugadorActual));

                node.addFill(fill);

                // Llamada recursiva incrementando el nivel
                generaFills(fill, nivell + 1, seguentJugador);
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
