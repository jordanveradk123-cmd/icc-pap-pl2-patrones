package icc.pap.u1.patrones.juego;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import icc.pap.u1.patrones.decorator.ComidaDecorador;
import icc.pap.u1.patrones.decorator.DecoradorPuntuacionDoble;
import icc.pap.u1.patrones.decorator.DecoradorVelocidad;
import icc.pap.u1.patrones.decorator.ReglasBase;
import icc.pap.u1.patrones.decorator.ReglasJuego;
import icc.pap.u1.patrones.decorator.SerpienteDecorador;
import icc.pap.u1.patrones.modelo.Comida;
import icc.pap.u1.patrones.modelo.Direccion;
import icc.pap.u1.patrones.modelo.Serpiente;
import icc.pap.u1.patrones.modelo.TipoComida;
import icc.pap.u1.patrones.observer.ObserverPartida;
import icc.pap.u1.patrones.prototype.RegistroComidas;
import icc.pap.u1.patrones.state.EstadoPartida;
import icc.pap.u1.patrones.state.EstadoPreparado;
import icc.pap.u1.patrones.state.EstadoTerminado;

public class Partida {
    public static final int ANCHO = 20;
    public static final int ALTO = 20;

    private Serpiente serpiente;
    private SerpienteDecorador serpienteDecorada;
    private Comida comida;
    private final RegistroComidas registro = new RegistroComidas();
    private EstadoPartida estado = new EstadoPreparado();
    private ReglasJuego reglas = new ReglasBase();
    private int puntaje = 0;
    private final List<ObserverPartida> observadores = new ArrayList<>();
    private final Random random = new Random();
    private Direccion direccion = Direccion.DERECHA;

    public Partida() {
        resetear();
    }

    // --- Observer ---
    public void agregarObservador(ObserverPartida o) {
        observadores.add(o);
    }

    private void avisarPuntaje() {
        for (var o : observadores)
            o.onPuntajeCambiado(puntaje);
    }

    private void avisarEstado() {
        for (var o : observadores)
            o.onEstadoCambiado(estado.nombre());
    }

    private void avisarComida(TipoComida t, int pts) {
        for (var o : observadores)
            o.onComidaComida(t, pts);
    }

    private void avisarFin() {
        for (var o : observadores)
            o.onJuegoTerminado(puntaje);
    }

    // --- State: delegar ---
    public void iniciar() {
        estado.iniciar(this);
        avisarEstado();
    }

    public void pausar() {
        estado.pausar(this);
        avisarEstado();
    }

    public void reanudar() {
        estado.reanudar(this);
        avisarEstado();
    }

    public void reiniciar() {
        estado.reiniciar(this);
        avisarEstado();
        avisarPuntaje();
    }

    public void tick() {
        estado.tick(this);
    }

    public void cambiarDireccion(Direccion d) {
        estado.cambiarDireccion(this, d);
    }

    public void setEstado(EstadoPartida e) {
        this.estado = e;
    }

    // --- Lógica que llama EstadoJugando ---
    public void avanzar() {
        serpiente.mover(getDireccion());
        if (serpiente.choca()) {
            setEstado(new EstadoTerminado());
            avisarEstado();
            avisarFin();
            return;
        }
        if (serpiente.come(comida)) {
            int pts = reglas.calcularPuntos(comida.getPuntosBase());
            puntaje += pts;
            serpiente.crecer(); // <--- ESTA ES LA QUE TE FALTABA PARA QUE CREZCA
            serpienteDecorada.come(comida); // para que cambie de color cada 25
            avisarPuntaje();
            avisarComida(comida.getTipo(), pts);
            aplicarEfecto(comida.getTipo());
            generarComidaAleatoria();
        }
        reglas = reglas.actualizarDuracion();
    }

    private void aplicarEfecto(TipoComida tipo) {
        if (tipo == TipoComida.PUNTUACION_DOBLE)
            reglas = new DecoradorPuntuacionDoble(reglas);
        if (tipo == TipoComida.VELOCIDAD)
            reglas = new DecoradorVelocidad(reglas);
    }

    public void resetear() {
        serpiente = new Serpiente();
        serpienteDecorada = new SerpienteDecorador(serpiente);
        puntaje = 0;
        reglas = new ReglasBase();
        setDireccion(Direccion.DERECHA);
        generarComidaAleatoria();
    }

    // --- Prototype + Decorator para la comida ---
    public void colocarComida(TipoComida tipo, int x, int y) {
        Comida base = registro.crearComida(tipo, x, y);
        comida = new ComidaDecorador(base);
    }

    public void generarComidaAleatoria() {
        TipoComida[] tipos = TipoComida.values();
        TipoComida t = tipos[random.nextInt(tipos.length)];
        int x, y;
        do {
            x = random.nextInt(ANCHO);
            y = random.nextInt(ALTO);
        } while (serpiente != null && serpiente.ocupa(x, y));
        colocarComida(t, x, y);
    }

    // --- Getters que usa la vista ---
    public Serpiente getSerpiente() {
        return serpiente;
    }

    public Comida getComida() {
        return comida;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getLongitud() {
        return serpiente.getCuerpo().size();
    }

    public String getNombreEstado() {
        return estado.nombre();
    }

    public String getDescripcionEfectos() {
        return reglas.descripcionEfectos();
    }

    public int getIntervaloMs() {
        return reglas.getIntervaloMs();
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion d) {
        this.direccion = d;
    }
}