package icc.pap.u1.patrones.observer;

import icc.pap.u1.patrones.modelo.TipoComida;

public interface ObserverPartida {
    void onPuntajeCambiado(int puntaje);

    void onComidaComida(TipoComida tipo, int puntosGanados);

    void onEstadoCambiado(String nuevoEstado);

    void onJuegoTerminado(int puntajeFinal);
}