import java.util.Random;

import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int DISTANCIA = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < cartas.length; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        int posicion = MARGEN_IZQUIERDA + DISTANCIA * (TOTAL_CARTAS - 1);
        for (Carta carta : cartas) {
            carta.mostrar(pnl, posicion, MARGEN_SUPERIOR);
            posicion -= DISTANCIA;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        int[] contadores = new int[NombreCarta.values().length];

        for (Carta carta : cartas) {
            contadores[carta.getnombre().ordinal()]++;
        }
        String resultado = "";
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                resultado += Grupo.values()[contadores[i]] + " de " + NombreCarta.values()[i] + "\n";

            }
        }

        return resultado.isEmpty() ? "No se encontraron grupos" : "GRUPOS:\n" + resultado;
    }

    public String getEscalera() {
        int[][] CartasObtenidas = new int[Pinta.values().length][NombreCarta.values().length];
        String resultado = "";

        for (Carta carta : cartas) {
            int pinta = carta.getPinta().ordinal();
            int valor = carta.getnombre().ordinal();
            CartasObtenidas[pinta][valor] = 1;
        }
        for (int i = 0; i < Pinta.values().length; i++) {
            int consecutivas = 0;
            int inicio = -1;

            for (int j = 0; j < NombreCarta.values().length; j++) {
                if (CartasObtenidas[i][j] == 1) {
                    if (consecutivas == 0) {
                        inicio = j;
                    }
                    consecutivas++;
                } else {
                    if (consecutivas >= 2) {
                        resultado += Grupo.values()[consecutivas] + " de " + Pinta.values()[i] + " desde "
                                + NombreCarta.values()[inicio] + " hasta " + NombreCarta.values()[j - 1] + "\n";
                    }
                    consecutivas = 0;
                }

            }
            if (consecutivas >= 2) {
                resultado += Grupo.values()[consecutivas] + " de " + Pinta.values()[i] + " desde "
                        + NombreCarta.values()[inicio] + " hasta "
                        + NombreCarta.values()[NombreCarta.values().length - 1] + "\n";
            }
        }

        return resultado.isEmpty() ? "No se encontraron Escaleras"
                : "ESCALERAS:\n" + resultado;

    }

    public String getPuntaje() {
        int[] puntaje = { 10, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10 };
        int[] contadores = new int[NombreCarta.values().length];

        for (Carta carta : cartas) {
            contadores[carta.getnombre().ordinal()]++;
        }

        int puntos = 0;

        for (Carta carta : cartas) {
            if (contadores[carta.getnombre().ordinal()] == 1) {
                    puntos += puntaje[carta.getnombre().ordinal()];
            }
        }
        return "puntaje: " + String.valueOf(puntos);
    }
}