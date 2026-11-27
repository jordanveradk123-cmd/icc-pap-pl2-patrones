package icc.pap.u1.patrones.modelo;

import java.awt.Point;
import java.util.LinkedList;
import java.util.List;

public class Serpiente {
    private LinkedList<Point> cuerpo = new LinkedList<>();
    private boolean debeCrecer = false;

    public Serpiente() {
        // Empieza con 3 pedazos en el centro
        cuerpo.add(new Point(10, 10));
        cuerpo.add(new Point(9, 10));
        cuerpo.add(new Point(8, 10));
    }

    public void mover(Direccion d) {
        Point cabeza = cuerpo.getFirst();
        Point nuevaCabeza = new Point(cabeza.x + d.dx, cabeza.y + d.dy);
        cuerpo.addFirst(nuevaCabeza);

        if (!debeCrecer) {
            cuerpo.removeLast(); // si no comió, se le quita la cola
        }
        debeCrecer = false;
    }

    public void crecer() {
        debeCrecer = true;
    }

    public boolean come(Comida comida) {
        return cuerpo.getFirst().equals(comida.getPosicion());
    }

    public boolean choca() {
        Point cabeza = cuerpo.getFirst();
        // Choca con la pared - tablero de 30x30
        if (cabeza.x < 0 || cabeza.x >= 30 || cabeza.y < 0 || cabeza.y >= 30) {
            return true;
        }
        // Choca con su propio cuerpo
        for (int i = 1; i < cuerpo.size(); i++) {
            if (cabeza.equals(cuerpo.get(i))) {
                return true;
            }
        }
        return false;
    }

    public List<Point> getCuerpo() {
        return cuerpo;
    }
}


