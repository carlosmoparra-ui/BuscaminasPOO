
package org.example.vista;

import org.example.modelo.Casilla;
import org.example.modelo.Tablero;

public class VistaConsola {

    public void mostrarTablero(Tablero tablero, boolean mostrarMinas) {

        System.out.println("\n   1 2 3 4 5 6 7 8 9 10");

        for (int f = 0; f < tablero.getTamano(); f++) {

            System.out.print((char) ('A' + f) + "  ");

            for (int c = 0; c < tablero.getTamano(); c++) {

                Casilla casilla = tablero.obtenerCasilla(f, c);

                if (casilla.estaDescubierta() ||
                    (mostrarMinas && casilla.tieneMina())) {

                    if (casilla.tieneMina()) {
                        System.out.print("X ");
                    } else {
                        System.out.print(casilla.getMinasCercanas() + " ");
                    }

                } else if (casilla.estaMarcada()) {
                    System.out.print("F ");
                } else {
                    System.out.print("# ");
                }
            }

            System.out.println();
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
