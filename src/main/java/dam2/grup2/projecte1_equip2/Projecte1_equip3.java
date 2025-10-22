/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
/*
*
* Classe principal del joc
*/
package dam2.grup2.projecte1_equip2;
import dam2.grup2.entities.Player;
import dam2.grup2.logic.Score;
import dam2.grup2.game.GameEngine;
import dam2.grup2.game.User;
import java.util.Scanner;


/**
 *
 * @author alber
 */
public class Projecte1_equip3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean play = true;

        System.out.println("Bienvenido a Conecta 4");
       while (play) {
            System.out.println("\nSelecciona modo de juego:");
            System.out.println("1. Humano vs Humano");
            System.out.println("2. Humano vs IA");
            System.out.print("Elige opción (1 o 2): ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir salto de línea

            User jugador1 = crearJugador(scanner, "Jugador 1", 'X');
            User jugador2;

            if (opcion == 2) {
                // Modo Humano vs IA
                jugador2 = crearIA("Computadora", 'O', 4);
            } else {
                // Modo Humano vs Humano
                jugador2 = crearJugador(scanner, "Jugador 2", 'O');
            }

            // Crear y ejecutar partida
            GameEngine partida = new GameEngine(jugador1, jugador2);
            partida.startGame();

            // Preguntar si desea jugar otra vez
            System.out.print("\n¿Deseas jugar otra partida? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (!respuesta.equals("s") && !respuesta.equals("si")) {
                play = false;
                System.out.println("¡Gracias por jugar! Hasta la próxima.");
            }
        }

        scanner.close();
    }

    private static User crearJugador(Scanner scanner, String etiqueta, char simbolo) {
        System.out.printf("%s - introduce tu nombre: ", etiqueta);
        String nombre = scanner.nextLine();
        Player player = new Player(nombre, simbolo);
        return new User(nombre, player);
    }

    private static User crearIA(String nombre, char simbolo, int profundidad) {
        Player iaPlayer = new Player(nombre, simbolo);
        Score heuristica = new Score();
        return new User(nombre, iaPlayer, heuristica, profundidad);
    }
}