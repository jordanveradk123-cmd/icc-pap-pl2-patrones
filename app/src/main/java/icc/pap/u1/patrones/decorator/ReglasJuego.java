package icc.pap.u1.patrones.decorator;

public interface ReglasJuego {
    int calcularPuntos(int puntosBase);
    int getIntervaloMs();
    String descripcionEfectos();
    ReglasJuego actualizarDuracion(); // Devuelve las reglas vigentes (se desenvuelve al expirar)
}
