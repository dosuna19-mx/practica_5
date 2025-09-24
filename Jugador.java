import java.util.List;
import java.util.ArrayList;


public class Jugador {
    // ATRIBUTOS 
    public String nombre;
    private List<Carta> mano;

    // CONSTRUCTOR
    public Jugador(String string) {
        this.nombre = string;
        this.mano = new ArrayList<>();
    }

    // MÉTODOS PARA ASIGNAR UNA CARTA A LA MANO
    public void asignarCartas(List<Carta> cartas) {
        mano.addAll(cartas);
    }

    // MÉTODO PARA SACAR UNA CARTA DE LA MANO
    public Carta sacarCarta() {
        if (!mano.isEmpty()) {
            return mano.remove(0);
        }
        return null; // REROTNAR NULL SI NO HAY CARTAS
    }

    // GETTER PARA OBTENER LA MANO DEL JUGADOR
    public List<Carta> getMano() {
        return mano;
    }

    // MÉTODO PARA MOSTRAR LA INFORMACIÓN DEL JUGADOR
    public void mostrarInfo() {
        System.out.println("Jugador: " + nombre);
        System.out.println("Cartas en mano:");
        for (Carta carta : mano) {
            System.out.println("  " + carta.toString());
        }
    }
}

