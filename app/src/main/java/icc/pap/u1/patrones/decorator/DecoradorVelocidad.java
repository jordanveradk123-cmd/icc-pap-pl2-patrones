package icc.pap.u1.patrones.decorator;

public class DecoradorVelocidad extends DecoradorReglas {
    public static final int DURACION_TICKS = 40;

    public DecoradorVelocidad(ReglasJuego envuelto) {
        super(envuelto, DURACION_TICKS);
    }

    @Override
    public int getIntervaloMs() {
        return Math.max(40, envuelto.getIntervaloMs() -100);
    }

    @Override
    public String descripcionEfectos() {
        String base = envuelto.descripcionEfectos();
        String actual = "Velocidad (" + ticksRestantes + " ticks)";
        return base.equals("Ninguno") ? actual : base + " + " + actual;
    }
}