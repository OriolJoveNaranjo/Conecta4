/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/*
*
* Classe principal del joc
*/
package dam2.grup2.projecte1_equip2;
import dam2.grup2.entities.*;
import dam2.grup2.logic.*;
import dam2.grup2.entities.Player;
import dam2.grup2.logic.Score;
import dam2.grup2.game.GameEngine;
import dam2.grup2.game.Usuari;
import java.util.Scanner;

import dam2.grup2.entities.Board;
import dam2.grup2.entities.Node;
import dam2.grup2.logic.TreeBuilder;

/**
 *
 * @author alber
 */
public class Projecte1_equip3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido a Conecta 4");
        System.out.println("Selecciona modo de juego:");
        System.out.println("1. Humano vs Humano");
        System.out.println("2. Humano vs IA");
        System.out.print("Elige opción (1 o 2): ");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // Consumir salto de línea

        Usuari jugador1 = crearJugador(scanner, "Jugador 1", 'X');
        Usuari jugador2;

        if (opcion == 2) {
            // Modo Humano vs IA
            jugador2 = crearIA("Computadora", 'O', 4);
        } else {
            // Modo Humano vs Humano
            jugador2 = crearJugador(scanner, "Jugador 2", 'O');
        }

        GameEngine partida = new GameEngine(jugador1, jugador2);
        partida.iniciarPartida();

        scanner.close();
    }

    private static Usuari crearJugador(Scanner scanner, String etiqueta, char simbolo) {
        System.out.printf("%s - introduce tu nombre: ", etiqueta);
        String nombre = scanner.nextLine();
        Player player = new Player(nombre, simbolo);
        return new Usuari(nombre, player);
    }

    private static Usuari crearIA(String nombre, char simbolo, int profundidad) {
        Player iaPlayer = new Player(nombre, simbolo);
        Score heuristica = new Score();
        return new Usuari(nombre, iaPlayer, heuristica, profundidad);
    }
}