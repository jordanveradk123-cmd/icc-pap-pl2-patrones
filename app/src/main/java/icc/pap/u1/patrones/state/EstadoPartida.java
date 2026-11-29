package icc.pap.u1.patrones.state;
import icc.pap.u1.patrones.juego.Partida;

import icc.pap.u1.patrones.modelo.Direccion;

public interface EstadoPartida {
    void iniciar(Partida p);
    void pausar(Partida p);
    void reanudar(Partida p);
    void reiniciar(Partida p);
    void tick(Partida p);
    void cambiarDireccion(Partida p, Direccion dir);
    String nombre();
}