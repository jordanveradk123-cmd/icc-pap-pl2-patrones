package icc.pap.u1.patrones.state;
import icc.pap.u1.patrones.juego.Partida;
import icc.pap.u1.patrones.modelo.Direccion;

public class EstadoTerminado implements EstadoPartida {
    @Override
    /* Inválida: hay que Reiniciar */
    public void iniciar(Partida p) {
    }

    /* Inválida */
    @Override
    public void pausar(Partida p) {
    }

    /* Inválida */
    @Override
    public void reanudar(Partida p) {
    }

    @Override
    public void reiniciar(Partida p) {
        p.resetear();
        p.setEstado(new EstadoPreparado());
    }

    /* Bloqueado */
    @Override
    public void tick(Partida p) {
    }

    /* Bloqueado */
    @Override
    public void cambiarDireccion(Partida p, Direccion d) {
    }

    @Override
    public String nombre() {
        return "TERMINADO";
    }

}
