/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author alber
 */
/**
 * Representa una ficha colocada por un jugador en el tablero.
 * Una vez colocada, la ficha no puede moverse.
 */
public class Move {

    /** Jugador propietario de la ficha */
    private final Player owner;

    /**
     * Crea una ficha asociada a un jugador.
     * @param owner jugador propietario de la ficha
     */
    public Move(Player owner) {
        this.owner = owner;
    }

    /** @return jugador propietario de la ficha */
    public Player getOwner() {
        return owner;
    }
}

