package org.example.Logic;

public class CronometroLogic {
    private long inicioMillis;
    private long tempoAcumuladoMillis;
    private boolean aCorrer;

    public void iniciar() {
        if (!aCorrer) {
            inicioMillis = System.currentTimeMillis();
            aCorrer = true;
        }
    }

    public void parar() {
        if (aCorrer) {
            tempoAcumuladoMillis += System.currentTimeMillis() - inicioMillis;
            aCorrer = false;
        }
    }

    public void reiniciar() {
        inicioMillis = 0;
        tempoAcumuladoMillis = 0;
        aCorrer = false;
    }

    public long getSegundos() {
        long totalMillis = tempoAcumuladoMillis;
        if (aCorrer) {
            totalMillis += System.currentTimeMillis() - inicioMillis;
        }
        return totalMillis / 1000;
    }
}