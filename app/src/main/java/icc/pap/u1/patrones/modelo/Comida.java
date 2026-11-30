package icc.pap.u1.patrones.modelo;

public class Comida implements Cloneable {
    private int x;
    private int y;
    private final int puntosBase;
    private final TipoComida tipo;

    public Comida(TipoComida tipo, int puntosBase) {
        this.tipo = tipo;
        this.puntosBase = puntosBase;
        this.x = 0;
        this.y = 0;
    }
    //  Prototype
    @Override
    public Comida clone() {
        try {
            return (Comida) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar comida", e);
        }
    }

    public void setPosicion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPuntosBase() {
        return puntosBase;
    }

    public TipoComida getTipo() {
        return tipo;
    }
}