package icc.pap.u1.patrones.decorator;

public class ReglasBase implements ReglasJuego {
    public static final int INTERVALO_BASE_MS = 160;

    @Override
    public int calcularPuntos(int puntosBase) {
        return puntosBase;
    }

    @Override
    public int getIntervaloMs() {
        return INTERVALO_BASE_MS;
    }

    @Override
    public String descripcionEfectos() {
        return "Ninguno";
    }

    @Override
    public ReglasJuego actualizarDuracion() {
        return this;
    }
}
