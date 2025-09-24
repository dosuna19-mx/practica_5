import java.util.*;

public class Juego {
    // MÉTODO PRINCIPAL PARA EJECUTAR EL JUEGO
    public static void main(String[] argrs) {
        
        // Crear y barajar el mazo
        Mazo mazo = new Mazo();
        mazo.barajar();

        // Crear jugadores
        List<Jugador> jugadores = new ArrayList<>();
        jugadores.add(new Jugador("Juan"));
        jugadores.add(new Jugador("Ana"));
        jugadores.add(new Jugador("Luis"));

        // Repartir cartas a cada jugador
        int cartasPorJugador = 1;
        
        // Repartir cartas
        for (Jugador jugador : jugadores) {
            List<Carta> mano = mazo.repartirCarta(cartasPorJugador);
            jugador.asignarCartas(mano);
        }

        // Mostrar la información de cada jugador
        for (Jugador jugador : jugadores) {
            jugador.mostrarInfo();
            System.out.println();
        }

        // Sacar una carta de la mano del primer jugador y regresarla al mazo
        Carta cartaRegresada = jugadores.get(0).sacarCarta();
        if (cartaRegresada != null) {
            mazo.agregarCarta(cartaRegresada);
        }

        // Mostrar cartas restantes en el mazo
            System.out.println("Cartas restantes en el mazo: " + mazo.cartasRestantes());
        }
}