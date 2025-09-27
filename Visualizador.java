public class Visualizador {

    public static void main(String[] args) {
        Visualizador v = new Visualizador();
        Carta carta = new Carta(5, Carta.TIPO.CORAZONES);
        v.Carta(carta, 0);
    }

    // POSICIONES DE LOS SIMBOLOS SEGUN EL VALOR DE LA CARTA
    private int[][] getPosicionSimbolo(int valor) {
        // SWITCH PARA DEFINIR LAS POSICIONES DE LOS SIMBOLOS SEGUN EL VALOR
        switch (valor) {
            case 1: // As
                return new int[][] { {40, 105} };
            case 2:
                return new int[][] { {40, 80}, {40, 130} };
            case 3:
                return new int[][] { {40, 70}, {40, 105}, {40, 140} };
            case 4:
                return new int[][] { {25, 80}, {55, 80}, {25, 130}, {55, 130} };
            case 5:
                return new int[][] { {25, 80}, {55, 80}, {40, 105}, {25, 130}, {55, 130} };
            case 6:
                return new int[][] { {25, 80}, {55, 80}, {25, 105}, {55, 105}, {25, 130}, {55, 130} };
            case 7:
                return new int[][] { {25, 70}, {55, 70}, {25, 95}, {55, 95}, {40, 115}, {25, 140}, {55, 140} };
            case 8:
                return new int[][] { {25, 70}, {55, 70}, {25, 95}, {55, 95}, {25, 130}, {55, 130}, {25, 155}, {55, 155} };
            case 9:
                return new int[][] { {25, 70}, {55, 70}, {25, 95}, {55, 95}, {40, 115}, {25, 130}, {55, 130}, {25, 155}, {55, 155} };
            case 10:
                return new int[][] { {25, 70}, {55, 70}, {25, 95}, {55, 95}, {25, 115}, {55, 115}, {25, 140}, {55, 140}, {25, 165}, {55, 165} };
            default:
                return new int[0][0];
        }
        
    }

    public void Carta(Carta carta, int posicion) {
        int x = 50 + posicion * 120;
        int y = 50;

        // TAMAÑO CARTA
        int tamanoBorde = 110;
        int tamanoFondo = 100;
        int margen = 5;

        // BORDES DE LA CARTA
        Square borde1 = new Square();
        borde1.changeColor("black");
        borde1.changeSize(tamanoBorde);
        borde1.moveHorizontal(x - 310 - margen);
        borde1.moveVertical(y - 120 - margen);
        borde1.makeVisible();

        // SEGUNDO BORDE
        Square borde2 = new Square();
        borde2.changeColor("black");
        borde2.changeSize(tamanoBorde);
        borde2.moveHorizontal(x - 310 - margen);
        borde2.moveVertical(y - 20 - margen);
        borde2.makeVisible();

        // CUADRO BLANCO DE LA CARTA
        Square fondo1 = new Square();
        fondo1.changeColor("white");
        fondo1.changeSize(tamanoFondo);
        fondo1.moveHorizontal(x - 310);
        fondo1.moveVertical(y - 120);
        fondo1.makeVisible();
        
        // SEGUNDO CUADRO BLANCO DE LA CARTA
        Square fondo2 = new Square();
        fondo2.changeColor("white");
        fondo2.changeSize(tamanoFondo);
        fondo2.moveHorizontal(x - 310);
        fondo2.moveVertical(y - 20);
        fondo2.makeVisible();

        // DIBUJAR SIMBOLOS Y VALORES DE LA CARTA
        String simbolo = "";
        String color = "black";
        switch (carta.tipo) {
            case CORAZONES:
                simbolo = "\u2665";
                color = "red";
                break;
            case DIAMANTES:
                simbolo = "\u2666";
                color = "red";
                break;
            case TREBOLES:
                simbolo = "\u2663";
                color = "green";
                break;
            case PICAS:
                simbolo = "\u2660";
                color = "black";
                break;
        }

        Canvas canvas = Canvas.getCanvas();

        if (carta.getValorNumerico() <= 10) {
            int[][] posiciones = getPosicionSimbolo(carta.getValorNumerico());
            // SIMBOLOS MULTIPLES (1 a 10)
            for (int[] pos : posiciones) {  
                // POSICION RELATIVA
                canvas.drawText(this, color, simbolo, x + pos[0], y + pos[1], 32);
            }
        } else {
            // SIMBOLO CENTRAL (J, Q, K)
            canvas.drawText(this, color, simbolo, x + 35, y + 105, 48);
        }

        // ESQUINA SUPERIOR IZQUIERDA
        canvas.drawText(this, "black", carta.valorAtipo(), x + 10, y + 30, 18);
        canvas.drawText(this, color, simbolo, x + 10, y + 50, 14);

        // ESQUINA INFERIOR DERECHA
        canvas.drawText(this, "black", carta.valorAtipo(), x + 75, y + 170, 18);
        canvas.drawText(this, color, simbolo, x + 75, y + 190, 14);
    }
}