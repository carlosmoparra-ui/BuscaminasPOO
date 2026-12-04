
package org.example.controlador;

import org.example.modelo.Casilla;
import org.example.modelo.Tablero;

public class JuegoControlador {

    private Tablero tablero;
    private boolean terminado;
    private boolean gano;

    public JuegoControlador() {
        tablero = new Tablero();
        terminado = false;
        gano = false;
    }

    public String descubrir(int fila, int columna) {
        if (terminado) {
            return "El juego ya terminó";
        }

        Casilla casilla = tablero.obtenerCasilla(fila, columna);

        if (casilla.estaDescubierta()) {
            return "Casilla ya descubierta";
        }

        if (casilla.estaMarcada()) {
            return "Retira la bandera primero";
        }

        if (casilla.tieneMina()) {
            casilla.descubrir();
            terminado = true;
            gano = false;
            return "¡Encontraste una mina! Fin del juego";
        }

        descubrirZona(fila, columna);

        if (tablero.hayVictoria()) {
            terminado = true;
            gano = true;
            return "¡Felicidades! ¡Ganaste!";
        }

        return "Casilla descubierta";
    }

    private void descubrirZona(int fila, int columna) {
        if (fila < 0 || fila >= tablero.getTamano() ||
            columna < 0 || columna >= tablero.getTamano()) {
            return;
        }

        Casilla casilla = tablero.obtenerCasilla(fila, columna);

        if (casilla.estaDescubierta() || casilla.estaMarcada() ||
            casilla.tieneMina()) {
            return;
        }

        casilla.descubrir();

        if (casilla.getMinasCercanas() == 0) {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i != 0 || j != 0) {
                        descubrirZona(fila + i, columna + j);
                    }
                }
            }
        }
    }

    public void cambiarMarca(int fila, int columna) {
        if (!terminado) {
            Casilla casilla = tablero.obtenerCasilla(fila, columna);

            if (!casilla.estaDescubierta()) {
                casilla.cambiarMarca();
            }
        }
    }

    public Tablero getTablero() {
        return tablero;
    }

    public boolean isTerminado() {
        return terminado;
    }

    public boolean isGano() {
        return gano;
    }
}
