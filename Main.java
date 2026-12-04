
package org.example;

import java.util.Random;
import java.util.Scanner;
import java.io.*;

public class Main {

    static final int TAM = 10;
    static final int MINAS = 10;

    static char[][] tablero = new char[TAM][TAM];
    static boolean[][] descubierta = new boolean[TAM][TAM];
    static boolean[][] marcada = new boolean[TAM][TAM];

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        colocarMinas();
        calcularNumeros();

        boolean jugando = true;

        System.out.println("=== BUSCAMINAS ===");
        System.out.println("D A5 = Descubrir");
        System.out.println("M A5 = Marcar mina");
        System.out.println("G = Guardar partida");
        System.out.println("C = Cargar partida");
        System.out.println("S = Salir");

        while (jugando) {

            mostrarTablero(false);

            System.out.print("\nComando: ");
            String entrada = teclado.nextLine().trim().toUpperCase();

            if (entrada.equals("S")) {
                break;
            }

            if (entrada.equals("G")) {
                try {
                    guardar();
                    System.out.println("Partida guardada correctamente.");
                } catch (Exception e) {
                    System.out.println("Error al guardar.");
                }
                continue;
            }

            if (entrada.equals("C")) {
                try {
                    cargar();
                    System.out.println("Partida cargada correctamente.");
                } catch (Exception e) {
                    System.out.println("No existe una partida guardada.");
                }
                continue;
            }

            try {
                String[] partes = entrada.split("\\s+");

                if (partes.length != 2) {
                    System.out.println("Usa D A5 o M A5.");
                    continue;
                }

                String comando = partes[0];
                String coordenada = partes[1];

                int fila = coordenada.charAt(0) - 'A';
                int columna = Integer.parseInt(
                    coordenada.substring(1)
                ) - 1;

                if (fila < 0 || fila >= TAM ||
                    columna < 0 || columna >= TAM) {
                    System.out.println("Coordenada incorrecta.");
                    continue;
                }

                if (comando.equals("M")) {

                    if (!descubierta[fila][columna]) {
                        marcada[fila][columna] =
                            !marcada[fila][columna];
                    }

                } else if (comando.equals("D")) {

                    if (marcada[fila][columna]) {
                        System.out.println("Quita la bandera primero.");
                        continue;
                    }

                    if (descubierta[fila][columna]) {
                        System.out.println("Casilla ya descubierta.");
                        continue;
                    }

                    if (tablero[fila][columna] == 'X') {
                        mostrarTablero(true);
                        System.out.println("¡Encontraste una mina! Fin del juego.");
                        jugando = false;
                    } else {
                        descubrir(fila, columna);

                        if (hayVictoria()) {
                            mostrarTablero(true);
                            System.out.println("¡Felicidades! ¡Ganaste!");
                            jugando = false;
                        }
                    }

                } else {
                    System.out.println("Comando incorrecto.");
                }

            } catch (Exception e) {
                System.out.println("Entrada incorrecta. Ejemplo: D A5.");
            }
        }

        System.out.println("Gracias por jugar.");
        teclado.close();
    }

    static void colocarMinas() {
        Random random = new Random();
        int colocadas = 0;

        while (colocadas < MINAS) {
            int fila = random.nextInt(TAM);
            int columna = random.nextInt(TAM);

            if (tablero[fila][columna] != 'X') {
                tablero[fila][columna] = 'X';
                colocadas++;
            }
        }
    }

    static void calcularNumeros() {

        for (int f = 0; f < TAM; f++) {
            for (int c = 0; c < TAM; c++) {

                if (tablero[f][c] == 'X') {
                    continue;
                }

                int minas = 0;

                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {

                        int nf = f + i;
                        int nc = c + j;

                        if (nf >= 0 && nf < TAM &&
                            nc >= 0 && nc < TAM &&
                            tablero[nf][nc] == 'X') {
                            minas++;
                        }
                    }
                }

                tablero[f][c] = (char) ('0' + minas);
            }
        }
    }

    static void descubrir(int f, int c) {

        if (f < 0 || f >= TAM || c < 0 || c >= TAM) {
            return;
        }

        if (descubierta[f][c] || marcada[f][c]) {
            return;
        }

        descubierta[f][c] = true;

        if (tablero[f][c] == '0') {

            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i != 0 || j != 0) {
                        descubrir(f + i, c + j);
                    }
                }
            }
        }
    }

    static void mostrarTablero(boolean mostrarMinas) {

        System.out.println("\n   1 2 3 4 5 6 7 8 9 10");

        for (int f = 0; f < TAM; f++) {

            System.out.print((char) ('A' + f) + "  ");

            for (int c = 0; c < TAM; c++) {

                if (descubierta[f][c] ||
                    (mostrarMinas && tablero[f][c] == 'X')) {
                    System.out.print(tablero[f][c] + " ");
                } else if (marcada[f][c]) {
                    System.out.print("F ");
                } else {
                    System.out.print("# ");
                }
            }

            System.out.println();
        }
    }

    static boolean hayVictoria() {

        for (int f = 0; f < TAM; f++) {
            for (int c = 0; c < TAM; c++) {

                if (tablero[f][c] != 'X' && !descubierta[f][c]) {
                    return false;
                }
            }
        }

        return true;
    }

    static void guardar() throws IOException {

        try (ObjectOutputStream salida =
             new ObjectOutputStream(
                 new FileOutputStream("partida.dat"))) {

            salida.writeObject(tablero);
            salida.writeObject(descubierta);
            salida.writeObject(marcada);
        }
    }

    static void cargar() throws IOException, ClassNotFoundException {

        try (ObjectInputStream entrada =
             new ObjectInputStream(
                 new FileInputStream("partida.dat"))) {

            tablero = (char[][]) entrada.readObject();
            descubierta = (boolean[][]) entrada.readObject();
            marcada = (boolean[][]) entrada.readObject();
        }
    }
}

