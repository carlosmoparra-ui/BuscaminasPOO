
package org.example;

import org.example.controlador.JuegoControlador;
import org.example.vista.VistaConsola;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        JuegoControlador juego = new JuegoControlador();
        VistaConsola vista = new VistaConsola();

        vista.mostrarMensaje("=== BUSCAMINAS ===");
        vista.mostrarMensaje("D A5 = Descubrir casilla");
        vista.mostrarMensaje("M A5 = Marcar o quitar bandera");
        vista.mostrarMensaje("S = Salir");

        while (!juego.isTerminado()) {

            vista.mostrarTablero(juego.getTablero(), false);

            System.out.print("\nComando: ");
            String entrada = teclado.nextLine().trim().toUpperCase();

            if (entrada.equals("S")) {
                break;
            }

            try {
                String[] partes = entrada.split("\\s+");

                if (partes.length != 2) {
                    vista.mostrarMensaje("Usa D A5 o M A5");
                    continue;
                }

                String comando = partes[0];
                String coordenada = partes[1];

                if (!coordenada.matches("[A-J](10|[1-9])")) {
                    vista.mostrarMensaje("Coordenada incorrecta");
                    continue;
                }

                int fila = coordenada.charAt(0) - 'A';
                int columna = Integer.parseInt(
                    coordenada.substring(1)
                ) - 1;

                if (comando.equals("D")) {
                    String mensaje = juego.descubrir(fila, columna);
                    vista.mostrarMensaje(mensaje);

                } else if (comando.equals("M")) {
                    juego.cambiarMarca(fila, columna);
                    vista.mostrarMensaje("Bandera actualizada");

                } else {
                    vista.mostrarMensaje("Comando incorrecto");
                }

            } catch (Exception e) {
                vista.mostrarMensaje("No se pudo procesar la entrada");
            }
        }

        if (juego.isTerminado()) {
            vista.mostrarTablero(juego.getTablero(), true);
        }

        vista.mostrarMensaje("Gracias por jugar");
        teclado.close();
    }
}
