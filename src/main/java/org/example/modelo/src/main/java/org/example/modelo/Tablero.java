
package org.example.modelo;

import java.util.Random;

public class Tablero {

    private final int TAM = 10;
    private final int MINAS = 10;
    private Casilla[][] casillas;

    public Tablero() {
        casillas = new Casilla[TAM][TAM];

        for (int f = 0; f < TAM; f++) {
            for (int c = 0; c < TAM; c++) {
                casillas[f][c] = new Casilla();
            }
        }

        colocarMinas();
        calcularNumeros();
    }

    private void colocarMinas() {
        Random random = new Random();
        int colocadas = 0;

        while (colocadas < MINAS) {
            int f = random.nextInt(TAM);
            int c = random.nextInt(TAM);

            if (!casillas[f][c].tieneMina()) {
                casillas[f][c].setTieneMina(true);
                colocadas++;
            }
        }
    }

    private void calcularNumeros() {
        for (int f = 0; f < TAM; f++) {
            for (int c = 0; c < TAM; c++) {
                if (casillas[f][c].tieneMina()) {
                    continue;
                }

                int contador = 0;

                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        int nf = f + i;
                        int nc = c + j;

                        if (dentro(nf, nc) &&
                            casillas[nf][nc].tieneMina()) {
                            contador++;
                        }
                    }
                }

                casillas[f][c].setMinasCercanas(contador);
            }
        }
    }

    private boolean dentro(int f, int c) {
        return f >= 0 && f < TAM && c >= 0 && c < TAM;
    }

    public Casilla obtenerCasilla(int f, int c) {
        if (!dentro(f, c)) {
            throw new IllegalArgumentException("Coordenada incorrecta");
        }
        return casillas[f][c];
    }

    public int getTamano() {
        return TAM;
    }

    public boolean hayVictoria() {
        for (int f = 0; f < TAM; f++) {
            for (int c = 0; c < TAM; c++) {
                Casilla casilla = casillas[f][c];

                if (!casilla.tieneMina() &&
                    !casilla.estaDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }
}
