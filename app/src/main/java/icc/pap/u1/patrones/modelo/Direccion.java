package icc.pap.u1.patrones.modelo;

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
        switch (keyCode) {
            case 38:
                return ARRIBA;
            case 40:
                return ABAJO;
            case 37:
                return IZQUIERDA;
            case 39:
                return DERECHA;
            default:
                return null;
        }
    }
}
