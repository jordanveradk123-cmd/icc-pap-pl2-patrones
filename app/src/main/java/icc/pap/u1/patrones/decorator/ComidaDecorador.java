package icc.pap.u1.patrones.decorator;

import icc.pap.u1.patrones.modelo.Comida;

public class ComidaDecorador extends Comida {
    private final Comida comida;
    private String colorActual = "rojo";

    private static final String[] COLORES = {
            "rojo", "dorado", "celeste", "blanco", "morado", "rosado", "verde"
    };

    public ComidaDecorador(Comida comida) {
        super(comida.getTipo(), comida.getPuntosBase());
        this.comida = comida;
        this.setPosicion(comida.getX(), comida.getY());
    }

    // Lo único que agrega el decorador: el color
    public void actualizarColor(int totalComidas) {
        int indice = (totalComidas / 25) % COLORES.length;
        colorActual = COLORES[indice];
    }

    public String getColor() {
        return colorActual;
    }

    // El decorador también se puede clonar, y no pierde su color
    @Override
    public Comida clone() {
        ComidaDecorador clon = new ComidaDecorador(comida.clone());
        clon.colorActual = this.colorActual;
        return clon;
    }

    // Delegar siempre a la comida real, no duplicar estado
    @Override
    public int getX() {
        return comida.getX();
    }

    @Override
    public int getY() {
        return comida.getY();
    }

    @Override
    public int getPuntosBase() {
        return comida.getPuntosBase();
    }
}