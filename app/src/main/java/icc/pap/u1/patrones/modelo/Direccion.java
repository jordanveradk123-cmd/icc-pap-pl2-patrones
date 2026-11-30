package icc.pap.u1.patrones.modelo;

import java.awt.event.KeyEvent;

public enum Direccion {
    ARRIBA(0, -1),
    ABAJO(0, 1),
    IZQUIERDA(-1, 0),
    DERECHA(1, 0);

    public final int dx;
    public final int dy;

    Direccion(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    // Para que no se devuelva en 180 y se muerda sola
    public boolean esOpuesta(Direccion otra) {
        if (otra == null)
            return false;
        return this.dx == -otra.dx && this.dy == -otra.dy;
    }

    public static Direccion desdeTecla(int keyCode) {
        return switch (keyCode) {
            case KeyEvent.VK_UP -> ARRIBA;
            case KeyEvent.VK_DOWN -> ABAJO;
            case KeyEvent.VK_LEFT -> IZQUIERDA;
            case KeyEvent.VK_RIGHT -> DERECHA;
            default -> null;
        };
    }
}
