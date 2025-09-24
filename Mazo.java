import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mazo {
    private List<Carta> cartas;

    public Mazo() {
        cartas = new ArrayList<>();
        for (Carta.TIPO tipo : Carta.TIPO.values()) {
            for (int valor = 1; valor <= 13; valor++) {
                cartas.add(new Carta(valor, tipo));
            }
        }
    }

    public void barajar() {
        Collections.shuffle(cartas);
    } 

    public List<Carta> repartirCarta (int cantidad) {
        List<Carta> mano = new ArrayList<>();
        for (int i = 0; i < cantidad && !cartas.isEmpty(); i++) {
            mano.add(cartas.remove(0));
        }
        return mano;
    }

    public void agregarCarta(Carta carta) {
        cartas.add(carta);
        System.out.println("Se regresó la carta: " + carta);
        System.out.println("Cartas totales en el mazo: " + cartasRestantes());
    }

    public Carta sacarCarta() {
        if (!cartas.isEmpty()) {
            return cartas.remove(0);
        }
        return null; // O lanzar una excepción si el mazo está vacío
    }



    public class RestablecerMazo {
        public void restablecerMazo() {
            cartas.clear();
            for (Carta.TIPO tipo : Carta.TIPO.values()) {
                for (int valor = 1; valor <= 13; valor++) {
                    cartas.add(new Carta(valor, tipo));
                }
            }
            barajar();
        }
    }

    public int cartasRestantes() {
        return cartas.size();
    }
}

