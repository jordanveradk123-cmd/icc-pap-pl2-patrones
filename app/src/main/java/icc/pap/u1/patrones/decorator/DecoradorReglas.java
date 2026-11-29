package icc.pap.u1.patrones.decorator;

public abstract class DecoradorReglas implements ReglasJuego {
    protected ReglasJuego envuelto;
    protected int ticksRestantes;

    public DecoradorReglas(ReglasJuego envuelto, int duracionTicks) {
        this.envuelto = envuelto;
        this.ticksRestantes = duracionTicks;
    }

    @Override
    public int calcularPuntos(int puntosBase) {
        return envuelto.calcularPuntos(puntosBase);
    }

    @Override
    public int getIntervaloMs() {
        return envuelto.getIntervaloMs();
    }

    @Override
    public ReglasJuego actualizarDuracion() {
        this.envuelto = envuelto.actualizarDuracion();
        this.ticksRestantes--;
        if (this.ticksRestantes <= 0) {
            return this.envuelto; // Se quita esta capa del decorador
        }
        return this;
    }
}
