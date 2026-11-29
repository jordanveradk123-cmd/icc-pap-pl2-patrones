package icc.pap.u1.patrones.patronadicional;

import java.util.EnumMap;
import java.util.Map;
import icc.pap.u1.patrones.modelo.TipoComida;
import icc.pap.u1.patrones.modelo.prototype.Comida;

public class RegistroComidas {
    private final Map<TipoComida, Comida> prototipos = new EnumMap<>(TipoComida.class);

    public RegistroComidas() {
        prototipos.put(TipoComida.NORMAL, new Comida(TipoComida.NORMAL, 10));
        prototipos.put(TipoComida.PUNTUACION_DOBLE, new Comida(TipoComida.PUNTUACION_DOBLE, 10));
        prototipos.put(TipoComida.VELOCIDAD, new Comida(TipoComida.VELOCIDAD, 10));
    }

    public Comida crearComida(TipoComida tipo, int x, int y) {
        Comida prototipo = prototipos.get(tipo);
        Comida clon = prototipo.clone();
        clon.setPosicion(x, y);
        return clon;
    }
}