package icc.pap.u1.patrones.decorator;

import icc.pap.u1.patrones.modelo.Serpiente;
import icc.pap.u1.patrones.modelo.prototype.Comida;

public class ComidaDecorador extends Comida {
    private Comida comida;
    private String colorActual = "rojo";

    private String[] colores = { "rojo", "dorado", "celeste", "blanco", "morado", "rosado", "verde" };

    public ComidaDecorador(Comida comida) {
        super(comida.getPuntos(), comida.getColor());
        this.comida = comida;
        this.setPosicion(comida.getX(), comida.getY());
    }

    // Este método lo llama Partida cada que la serpiente come
    public void actualizarColor(int totalComidas) {
        int indice = (totalComidas / 25) % colores.length;
        colorActual = colores[indice];
    }

    @Override
    public String getColor() {
        return colorActual;
    }

    @Override
    public Comida clone() {
        Comida clon = comida.clone();
        ComidaDecorador decorado = new ComidaDecorador(clon);
        decorado.colorActual = this.colorActual;
        return decorado;
    }

    @Override
    public void reposicionar(Serpiente serpiente) {
        comida.reposicionar(serpiente);
        this.setPosicion(comida.getX(), comida.getY());
    }

    @Override
    public int getX() {
        return comida.getX();
    }

    @Override
    public int getY() {
        return comida.getY();
    }

    @Override
    public int getPuntos() {
        return comida.getPuntos();
    }
}
