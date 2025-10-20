package dam2.grup2.game;

import dam2.grup2.entities.Board;
import dam2.grup2.logic.GameRules;
import dam2.grup2.logic.Score;

import java.util.List;

/**
 * Controla el bucle de juego de una partida de Conecta 4
 * alternando turnos entre dos instancias de Usuario.
 */
public class GameEngine {
    private final Board board = new Board();
    private final Usuari user1;
    private final Usuari user2;
    private final Score scoreHeuristic = new Score();

    /**
     * Construye el gestor de partida y enlaza los jugadores entre sí.
     *
     * @param user1 Primer jugador
     * @param user2 Segundo jugador
     */
    public GameEngine(Usuari user1, Usuari user2) {
        this.user1 = user1;
        this.user2 = user2;
        // Asignamos oponentes en la entidad Player
        user1.getPlayer().setOpponent(user2.getPlayer());
        user2.getPlayer().setOpponent(user1.getPlayer());
    }

    /**
     * Inicia la partida por consola y gestiona turnos, condiciones de victoria y empate.
     */
    public void iniciarPartida() {
        Usuari turnoActual = user1;
        Usuari turnoRival  = user2;

        while (true) {
            board.printBoard();
            System.out.printf("Turno de %s (%c)%n",
                turnoActual.getName(), turnoActual.getPlayer().getSymbol());

            int columna = turnoActual.chooseColumn(board);
            board.placeDisc(columna, turnoActual.getPlayer());

            // Evaluamos si alguien ha ganado
            int eval = scoreHeuristic.score(board, turnoActual.getPlayer());
            if (eval >= 10000) {
                board.printBoard();
                System.out.printf("¡%s gana la partida!%n", turnoActual.getName());
                break;
            }
            // Comprobamos si el rival ganó con su última ficha (amenaza retrospectiva)
            int evalRival = scoreHeuristic.score(board, turnoRival.getPlayer());
            if (evalRival >= 10000) {
                board.printBoard();
                System.out.printf("¡%s gana la partida!%n", turnoRival.getName());
                break;
            }

            // Empate: sin movimientos disponibles
            List<Integer> valid = GameRules.getValidMoves(board);
            if (valid.isEmpty()) {
                board.printBoard();
                System.out.println("La partida ha terminado en empate.");
                break;
            }

            // Intercambiamos turnos
            Usuari tmp = turnoActual;
            turnoActual = turnoRival;
            turnoRival = tmp;
        }
    }
}
