package icc.pap.u1.patrones.state;

import icc.pap.u1.patrones.decorator.ComidaDecorador;
import icc.pap.u1.patrones.decorator.SerpienteDecorador;
import icc.pap.u1.patrones.modelo.Direccion;
import icc.pap.u1.patrones.modelo.Serpiente;
import icc.pap.u1.patrones.modelo.prototype.Comida;

public class Partida {
    private EstadoPartida estado;
    private Serpiente serpiente;
    private Comida comida;
    private Comida prototipoComida; // Prototype de comida
    private Direccion direccion;
    private int puntaje;

    public Partida() {
        // CAMBIO 1: Ahora usas los decoradores
        this.serpiente = new SerpienteDecorador(new Serpiente());
        // Crea el prototipo una sola vez.
        this.prototipoComida = new ComidaDecorador(new Comida(10, "rojo"));
        // La comida es un clon del prototipo
        this.comida = prototipoComida.clone();
        this.comida.reposicionar(serpiente);
        this.estado = new EstadoPreparado();
    }

    // Delegacion la partida solo delega no decide los estados del juego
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

    void setEstado(EstadoPartida nuevo) {
        this.estado = nuevo;
    }

    public String getNombreEstado() {
        return estado.nombre();
    }

    void resetear() {
        // CAMBIO 2: En el reinicio también hay que volver a decorar
        // si no, pierdes el contador de comidas
        serpiente = new SerpienteDecorador(new Serpiente());
        prototipoComida = new ComidaDecorador(new Comida(10, "rojo"));
        // No hace una nueva comida si no es clone
        comida = prototipoComida.clone();
        comida.reposicionar(serpiente);
        direccion = Direccion.DERECHA;
        puntaje = 0;
    }

    void avanzar() {
        serpiente.mover(direccion);
        if (serpiente.come(comida)) {
            puntaje += comida.getPuntos();
            serpiente.crecer();

            // CAMBIO 3: Avisarle a la comida cuántas lleva comidas
            // para que cambie de color cada 25
            int total = ((SerpienteDecorador) serpiente).getComidas();
            Comida nueva = prototipoComida.clone();
            if (nueva instanceof ComidaDecorador decorada) {
                decorada.actualizarColor(total);
            }
            // Prototypes solo se crea cuando come
            comida = nueva;
            comida.reposicionar(serpiente);
        }
        if (serpiente.choca()) {
            setEstado(new EstadoTerminado());
        }
    }

    public Serpiente getSerpiente() {
        return serpiente;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion d) {
        this.direccion = d;
    }

    public Comida getComida() {
        return comida;
    }
}