package icc.pap.u1.patrones.modelo;

import java.awt.Point;
import java.util.Random;

public class Comida {
    private Point posicion;
    private Random rnd = new Random();

    public Comida() {
        reposicionar(null);
    }

    public void reposicionar(Serpiente serpiente) {
        // Busca una posición que NO esté encima de la serpiente
        do {
            posicion = new Point(rnd.nextInt(30), rnd.nextInt(30));
        } while (serpiente != null && serpiente.getCuerpo().contains(posicion));
    }

    public Point getPosicion() {
        return posicion;
    }
}