package icc.pap.u1.patrones.decorator;

import java.util.List;
import icc.pap.u1.patrones.modelo.Direccion;
import icc.pap.u1.patrones.modelo.Serpiente;
import icc.pap.u1.patrones.modelo.prototype.Comida;

public class SerpienteDecorador extends Serpiente {
    private Serpiente serpiente;
    private int comidas = 0;
    private String colorActual = "verde";

    // Paleta que va rotando cada 25 comidas
    private String[] colores = { "verde", "azul", "rojo", "amarillo", "morado", "rosado", "naranja" };

    public SerpienteDecorador(Serpiente serpiente) {
        this.serpiente = serpiente;
    }

    @Override
    public boolean come(Comida comida) {
        boolean comio = serpiente.come(comida);
        if (comio) {
            comidas++;
            // Cada 25 comidas cambia de color
            if (comidas % 25 == 0) {
                int indice = (comidas / 25) % colores.length;
                colorActual = colores[indice];
            }
        }
        return comio;
    }

    @Override
    public String getColor() {
        return colorActual;
    }

    public int getComidas() {
        return comidas;
    }

    // Delegar todo lo demás a la serpiente real
    @Override
    public void mover(Direccion d) {
        serpiente.mover(d);
    }

    @Override
    public void crecer() {
        serpiente.crecer();
    }

    @Override
    public boolean choca() {
        return serpiente.choca();
    }

    @Override
    public boolean ocupa(int x, int y) {
        return serpiente.ocupa(x, y);
    }

    @Override
    public int[] getCabeza() {
        return serpiente.getCabeza();
    }

    @Override
    public List<int[]> getCuerpo() {
        return serpiente.getCuerpo();
    }
}
