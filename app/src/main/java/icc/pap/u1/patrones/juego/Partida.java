package icc.pap.u1.patrones.juego;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import icc.pap.u1.patrones.juego.Partida;
import icc.pap.u1.patrones.decorator.DecoradorPuntuacionDoble;
import icc.pap.u1.patrones.decorator.DecoradorVelocidad;
import icc.pap.u1.patrones.decorator.ReglasBase;
import icc.pap.u1.patrones.decorator.ReglasJuego;
import icc.pap.u1.patrones.modelo.Direccion;
import icc.pap.u1.patrones.modelo.Serpiente;
import icc.pap.u1.patrones.modelo.TipoComida;
import icc.pap.u1.patrones.modelo.prototype.Comida;
import icc.pap.u1.patrones.patronadicional.RegistroComidas;
import icc.pap.u1.patrones.state.EstadoPartida;
import icc.pap.u1.patrones.state.EstadoPreparado;
import icc.pap.u1.patrones.state.EstadoTerminado;

public class Partida {
    public static final int TAMANO = 20;

    private EstadoPartida estado;
    private Serpiente serpiente;
    private Comida comida;
    private Direccion direccion;
    private Direccion ultimaDireccionAplicada;
    private int puntaje;
    private ReglasJuego reglas;
    private final RegistroComidas registroComidas;
    private final Random random = new Random();
    private String ultimoMensaje = "Presiona Iniciar para jugar.";

    public Partida() {
        this.registroComidas = new RegistroComidas();
        resetear();
        this.estado = new EstadoPreparado();
    }

    // Delegacion al patron State
    public void iniciar() { estado.iniciar(this); }
    public void pausar() { estado.pausar(this); }
    public void reanudar() { estado.reanudar(this); }
    public void reiniciar() { estado.reiniciar(this); }
    public void tick() { estado.tick(this); }
    public void cambiarDireccion(Direccion d) { estado.cambiarDireccion(this, d); }

    public void setEstado(EstadoPartida nuevo) {
        this.estado = nuevo;
    }

    public String getNombreEstado() {
        return estado.nombre();
    }

    public void resetear() {
        this.serpiente = new Serpiente();
        this.direccion = Direccion.DERECHA;
        this.ultimaDireccionAplicada = Direccion.DERECHA;
        this.puntaje = 0;
        this.reglas = new ReglasBase();
        this.comida = null;
        generarComidaAleatoria(TipoComida.NORMAL);
        this.ultimoMensaje = "Partida lista.";
    }

    public void avanzar() {
        this.ultimaDireccionAplicada = this.direccion;
        serpiente.mover(direccion);

        if (serpiente.choca()) {
            setEstado(new EstadoTerminado());
            ultimoMensaje = "Colisión detectada. Partida terminada.";
            return;
        }

        if (comida != null && serpiente.come(comida)) {
            puntaje += reglas.calcularPuntos(comida.getPuntosBase());
            serpiente.crecer();
            aplicarEfectoComida(comida.getTipo());
            comida = null;
        }

        // La duración de los efectos solo avanza en estado Jugando
        reglas = reglas.actualizarDuracion();
    }

    private void aplicarEfectoComida(TipoComida tipo) {
        if (tipo == TipoComida.PUNTUACION_DOBLE) {
            reglas = new DecoradorPuntuacionDoble(reglas);
            ultimoMensaje = "¡Efecto Puntuación Doble activado!";
        } else if (tipo == TipoComida.VELOCIDAD) {
            reglas = new DecoradorVelocidad(reglas);
            ultimoMensaje = "¡Efecto Velocidad activado!";
        }
    }

    public String ubicarComidaManual(String textoX, String textoY, TipoComida tipo) {
        int x, y;
        try {
            x = Integer.parseInt(textoX.trim());
            y = Integer.parseInt(textoY.trim());
        } catch (NumberFormatException e) {
            return "Error: X e Y deben ser números enteros.";
        }

        if (x < 0 || x >= TAMANO || y < 0 || y >= TAMANO) {
            return "Error: Coordenadas fuera del tablero (0 a " + (TAMANO - 1) + ").";
        }
        if (serpiente.ocupa(x, y)) {
            return "Error: La casilla (" + x + ", " + y + ") está ocupada por la serpiente.";
        }

        this.comida = registroComidas.crearComida(tipo, x, y);
        this.ultimoMensaje = "Comida " + tipo + " ubicada en (" + x + ", " + y + ").";
        return this.ultimoMensaje;
    }

    public String generarComidaAleatoria(TipoComida tipo) {
        List<int[]> libres = new ArrayList<>();
        for (int x = 0; x < TAMANO; x++) {
            for (int y = 0; y < TAMANO; y++) {
                if (!serpiente.ocupa(x, y)) {
                    libres.add(new int[] { x, y });
                }
            }
        }

        if (libres.isEmpty()) {
            setEstado(new EstadoTerminado());
            this.ultimoMensaje = "¡Tablero completo! No hay casillas libres. Partida terminada.";
            return this.ultimoMensaje;
        }

        int[] pos = libres.get(random.nextInt(libres.size()));
        this.comida = registroComidas.crearComida(tipo, pos[0], pos[1]);
        this.ultimoMensaje = "Comida " + tipo + " generada en (" + pos[0] + ", " + pos[1] + ").";
        return this.ultimoMensaje;
    }

    // Getters y setters
    public Direccion getDireccion() { return ultimaDireccionAplicada; }
    public void setDireccion(Direccion d) { this.direccion = d; }
    public Serpiente getSerpiente() { return serpiente; }
    public Comida getComida() { return comida; }
    public int getPuntaje() { return puntaje; }
    public ReglasJuego getReglas() { return reglas; }
    public String getUltimoMensaje() { return ultimoMensaje; }
}