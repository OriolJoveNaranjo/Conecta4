/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/*
*
* Classe principal del joc
*/
package com.mycompany.projecte1_equip3;

import entities.Board;
import entities.Node;
import logic.TreeBuilder;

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
