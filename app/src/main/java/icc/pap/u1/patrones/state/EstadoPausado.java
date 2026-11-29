package icc.pap.u1.patrones.state;
import icc.pap.u1.patrones.juego.Partida;
import icc.pap.u1.patrones.modelo.Direccion;

public class EstadoPausado implements EstadoPartida {
    /* Inválida */
    @Override
    public void iniciar(Partida p) {
    }

    /* Invalida ya está pausado */
    @Override
    public void pausar(Partida p) {
    }

    @Override
    public void reanudar(Partida p) {
        p.setEstado(new EstadoJugando());
    }

    @Override
    public void reiniciar(Partida p) {
        p.resetear();
        p.setEstado(new EstadoPreparado());
    }

    /* No avanza, se conserva posición */
    @Override
    public void tick(Partida p) {
    }

    /* Bloqueado */
    @Override
    public void cambiarDireccion(Partida p, Direccion d) {
    }

    @Override
    public String nombre() {
        return "PAUSADO";
    }

}
