package icc.pap.u1.patrones.decorator;

public class DecoradorPuntuacionDoble extends DecoradorReglas {
    public static final int DURACION_TICKS = 40;

    public DecoradorPuntuacionDoble(ReglasJuego envuelto) {
        super(envuelto, DURACION_TICKS);
    }

    @Override
    public int calcularPuntos(int puntosBase) {
        return envuelto.calcularPuntos(puntosBase) * 2;
    }

    @Override
    public String descripcionEfectos() {
        String base = envuelto.descripcionEfectos();
        String actual = "Puntos x2 (" + ticksRestantes + " ticks)";
        return base.equals("Ninguno") ? actual : base + " + " + actual;
    }
}
