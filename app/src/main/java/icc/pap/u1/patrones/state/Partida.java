package icc.pap.u1.patrones.state;

import icc.pap.u1.patrones.modelo.Comida;
import icc.pap.u1.patrones.modelo.Direccion;
import icc.pap.u1.patrones.modelo.Serpiente;

public class Partida {
    private EstadoPartida estado;
    private Serpiente serpiente;
    private Comida comida;
    private Direccion direccion;
    private int puntaje;

    public Partida() {
        this.serpiente = new Serpiente();
        this.comida = new Comida();
        this.estado = new EstadoPreparado();
    }

    // Delegacion la partida solo delega no decide Deciende los estados del juego
    public void iniciar() {
        estado.iniciar(this);
    }

    public void pausar() {
        estado.pausar(this);
    }

    public void reanudar() {
        estado.reanudar(this);
    }

    public void reiniciar() {
        estado.reiniciar(this);
    }

    public void tick() {
        estado.tick(this);
    }

    public void cambiarDireccion(Direccion d) {
        estado.cambiarDireccion(this, d);
    }

    // Solo los estados pueden cambiar el estado
    void setEstado(EstadoPartida nuevo) {
        this.estado = nuevo;
    }

    public String getNombreEstado() {
        return estado.nombre();
    }

    // Métodos que usan los estados
    void resetear() {
        serpiente = new Serpiente();
        comida = new Comida();
        direccion = Direccion.DERECHA;
        puntaje = 0;
    }

    void avanzar() {
        serpiente.mover(direccion);
        if (serpiente.come(comida)) {
            puntaje += 10;
            serpiente.crecer();
            comida.reposicionar(serpiente);
        }
        if (serpiente.choca()) {
            setEstado(new EstadoTerminado());
        }
    }

    // getter y Setter 
    public Serpiente getSerpiente() {
        return serpiente;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion d) {
        this.direccion = d;
    }
}