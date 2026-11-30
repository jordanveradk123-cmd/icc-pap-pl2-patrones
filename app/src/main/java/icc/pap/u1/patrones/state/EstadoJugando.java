package icc.pap.u1.patrones.state;
import icc.pap.u1.patrones.juego.Partida;
import icc.pap.u1.patrones.modelo.Direccion;

public class EstadoJugando implements EstadoPartida {

    // Invalida ya está jugando 
    @Override
    public void iniciar(Partida p) {
    }

    @Override
    public void pausar(Partida p) {
        p.setEstado(new EstadoPausado());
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

    @Override
    public void tick(Partida p) {
        p.avanzar();
    }

    @Override
    public void cambiarDireccion(Partida p, Direccion d) {
        // Evita reversa en 180 grados solo este estado lo sabe.
        if (!d.esOpuesta(p.getDireccion()))
            p.setDireccion(d);
    }

    @Override
    public String nombre() {
        return "JUGANDO";
    }
}