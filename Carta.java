public class Carta {
    // Crear un mazo de 52 cartas (4 figuras y 13 valores)
    private int valorNumerico;
    private TIPO tipo;

    public enum TIPO {
        CORAZONES, DIAMANTES, TREBOLES, PICAS
    }

    public Carta(int valorNumerico, Carta.TIPO tipo) {
        this.valorNumerico = valorNumerico;
        this.tipo = tipo;
    }

    public String valorAtipo() {
        switch (valorNumerico) {
            case 1:
                return "A";
            case 11:
                return "J";
            case 12:
                return "Q";
            case 13:
                return "K";
            default:
                return String.valueOf(valorNumerico);
        }
    }

    public int getValorNumerico() {
        return valorNumerico;
    }

    @Override
    public String toString(){
        return valorAtipo() + " de " + tipo;
    }

}


