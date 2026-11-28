package icc.pap.u1.patrones.modelo.prototype;

import java.util.Random;

import icc.pap.u1.patrones.modelo.Serpiente;

public class Comida implements Cloneable {
    private int x;
    private int y;
    private int puntos;
    private String color;
    private Random random = new Random();

    public Comida(int puntos, String color) {
        this.puntos = puntos;
        this.color = color;
    }

    @Override
    public Comida clone() {
        try {
            return (Comida) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setPosicion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void reposicionar(Serpiente serpiente) {
        int nx, ny;
        do {
            nx = random.nextInt(20);
            ny = random.nextInt(20);
        } while (serpiente.ocupa(nx, ny));
        this.x = nx;
        this.y = ny;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPuntos() {
        return puntos;
    }

    public String getColor() {
        return color;
    }
}