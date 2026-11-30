package icc.pap.u1.patrones.state;
import icc.pap.u1.patrones.juego.Partida;
import icc.pap.u1.patrones.modelo.Direccion;

public class EstadoPreparado implements EstadoPartida {

    @Override
    public void iniciar(Partida p) {
        p.setEstado(new EstadoJugando());
    }

    //Invalida no hay nada que pausar 
    @Override
    public void pausar(Partida p) {
    }

    /* Invalida */
    @Override
    public void reanudar(Partida p) {
    }

    @Override
    public void reiniciar(Partida p) {
        p.resetear();
    }

    // No avanza hasta Iniciar 
    @Override
    public void tick(Partida p) {
    }

    // Invalida 
    @Override
    public void cambiarDireccion(Partida p, Direccion d) {
    }

    @Override
    public String nombre() {
        return "PREPARADO";
    }
}
