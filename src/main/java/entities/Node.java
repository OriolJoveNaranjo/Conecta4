/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author orjon
 */
public class Node {
   private Board estat;          // Estat del taullel
    private int jugador;         // Jugador fa la jugada (x = 1, o = 2 y lloc buit es 0)
    private int columna;         // Columna on s'ha jugat la fitxa
    private int valor;           // Valor heurístic del node
    private Node pare;           // Node pare
    private List<Node> fills;    // Fills (següents jugades possibles)

    // Constructor principal
    public Node(Board estat, int jugador, int columna) {
        this.estat = estat;
        this.jugador = jugador;
        this.columna = columna;
        this.valor = 0;
        this.fills = new ArrayList<>();
        this.pare = null;
    }
    // Metodes getter y setter
    public Board getEstat() {
        return estat;
    }

    public void setEstat(Board estat) {
        this.estat = estat;
    }

    public int getJugador() {
        return jugador;
    }

    public void setJugador(int jugador) {
        this.jugador = jugador;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public Node getPare() {
        return pare;
    }

    public void setPare(Node pare) {
        this.pare = pare;
    }

    public List<Node> getFills() {
        return fills;
    }

    public void setFills(List<Node> fills) {
        this.fills = fills;
    }

    //Afegeix un fill i asigna un pare
    public void addFill(Node n) {
        this.fills.add(n);
        n.setPare(this);
    }
}
