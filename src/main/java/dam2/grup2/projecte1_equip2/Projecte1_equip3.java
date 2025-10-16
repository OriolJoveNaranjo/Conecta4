/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/*
*
* Classe principal del joc
*/
package dam2.grup2.projecte1_equip2;

import dam2.grup2.entities.Board;
import entities.Board;
import dam2.grup2.entities.Node;
import dam2.grup2.logic.TreeBuilder;

/**
 *
 * @author alber
 */
public class Projecte1_equip3 {

    public static void main(String[] args) {
        Board taulell = new Board();
        Node arrel = new Node(taulell, 2, -1);
        TreeBuilder.generaArbol(arrel);
        TreeBuilder.mostraArbre(arrel, 0);
    }
}
