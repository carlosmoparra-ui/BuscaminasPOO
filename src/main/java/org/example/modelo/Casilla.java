
package org.example.modelo;

public class Casilla {

    private boolean tieneMina;
    private boolean descubierta;
    private boolean marcada;
    private int minasCercanas;

    public boolean tieneMina() {
        return tieneMina;
    }

    public void setTieneMina(boolean tieneMina) {
        this.tieneMina = tieneMina;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public void descubrir() {
        descubierta = true;
    }

    public boolean estaMarcada() {
        return marcada;
    }

    public void cambiarMarca() {
        marcada = !marcada;
    }

    public int getMinasCercanas() {
        return minasCercanas;
    }

    public void setMinasCercanas(int minasCercanas) {
        this.minasCercanas = minasCercanas;
    }
}
