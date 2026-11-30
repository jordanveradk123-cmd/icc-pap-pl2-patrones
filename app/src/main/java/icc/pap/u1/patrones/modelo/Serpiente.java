package icc.pap.u1.patrones.modelo;

import java.util.ArrayList;
import java.util.List;

public class Serpiente {
    // Cada parte del cuerpo es un x, y
    private List<int[]> cuerpo;
    private boolean crecer = false;
    private String color = "verde";

    public Serpiente() {
        cuerpo = new ArrayList<>();
        cuerpo.add(new int[] { 10, 10 });
        cuerpo.add(new int[] { 9, 10 });
        cuerpo.add(new int[] { 8, 10 });
    }

    public void resetear() {
        cuerpo.clear();
        cuerpo.add(new int[] { 10, 10 });
        cuerpo.add(new int[] { 9, 10 });
        cuerpo.add(new int[] { 8, 10 });
        crecer = false;
        color = "verde";
    }

    public void mover(Direccion direccion) {
        int[] cabeza = getCabeza();
        int nx = cabeza[0];
        int ny = cabeza[1];

        switch (direccion) {
            case ARRIBA -> ny--;
            case ABAJO -> ny++;
            case IZQUIERDA -> nx--;
            case DERECHA -> nx++;
        }

        cuerpo.add(0, new int[] { nx, ny });
        if (crecer) {
            crecer = false; // No quita cola si no que crece en 1
        } else {
            cuerpo.remove(cuerpo.size() - 1); // quita cola quedando el mismo largo y se mueve
        }
    }

    public boolean come(Comida comida) {
        if (comida == null)
            return false;
        int[] cabeza = getCabeza();
        return cabeza[0] == comida.getX() && cabeza[1] == comida.getY();
    }

    public void crecer() {
        crecer = true;
    }

    public boolean choca() {
        int[] cabeza = getCabeza();
        // Choca con pared
        if (cabeza[0] < 0 || cabeza[0] >= 20 || cabeza[1] < 0 || cabeza[1] >= 20) {
            return true;
        }
        // Choca consigo misma
        for (int i = 1; i < cuerpo.size(); i++) {
            if (cabeza[0] == cuerpo.get(i)[0] && cabeza[1] == cuerpo.get(i)[1]) {
                return true;
            }
        }
        return false;
    }

    public boolean ocupa(int x, int y) {
        for (int[] parte : cuerpo) {
            if (parte[0] == x && parte[1] == y) {
                return true;
            }
        }
        return false;
    }

    public int[] getCabeza() {
        return cuerpo.get(0);
    }

    public List<int[]> getCuerpo() {
        return cuerpo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}