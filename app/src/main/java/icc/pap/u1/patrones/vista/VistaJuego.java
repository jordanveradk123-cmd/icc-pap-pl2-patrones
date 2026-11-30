package icc.pap.u1.patrones.vista;

import icc.pap.u1.patrones.juego.Partida;
import icc.pap.u1.patrones.modelo.Comida;
import icc.pap.u1.patrones.modelo.Direccion;
import icc.pap.u1.patrones.modelo.TipoComida;
import icc.pap.u1.patrones.observer.ObserverPartida;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class VistaJuego extends JFrame implements ObserverPartida {

    private final Partida partida;
    private final Timer timer;
    private final JPanel tablero;

    private final JLabel lblEstado = new JLabel("PREPARADO", SwingConstants.CENTER);
    private final JLabel lblPuntaje = new JLabel("Puntaje: 0  |  Longitud: 3");
    private final JLabel lblEfectoPuntos = new JLabel("⚡ x2 Puntos");
    private final JLabel lblEfectoVel = new JLabel("⚡ Velocidad");
    private final JPanel pillPuntos;
    private final JPanel pillVel;
    private final JLabel lblMensaje = new JLabel("✓ Listo para jugar - Usa las flechas para moverte");
    private final JComboBox<TipoComida> cbTipo = new JComboBox<>(TipoComida.values());
    private final JTextField txtX = new JTextField("8", 3);
    private final JTextField txtY = new JTextField("4", 3);

    // --- Colores pro ---
    private final Color FONDO = new Color(17, 24, 39);
    private final Color PANEL = new Color(31, 41, 55);
    private final Color TABLERO_A = new Color(22, 32, 48);
    private final Color TABLERO_B = new Color(27, 38, 56);
    private final Color VERDE_HEAD = new Color(16, 185, 129);
    private final Color VERDE_BODY = new Color(52, 211, 153);

    public VistaJuego(Partida partida) {
        super("SnakeLab - Minijuego con Patrones de Diseño");
        this.partida = partida;
        partida.agregarObservador(this);

        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(FONDO);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------- TOP ----------
        JPanel top = new JPanel(new BorderLayout(12, 0));
        top.setBackground(FONDO);
        top.setBorder(BorderFactory.createEmptyBorder(14, 16, 12, 16));

        JLabel titulo = new JLabel("🐍 SnakeLab");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);

        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblEstado.setForeground(new Color(253, 224, 71));
        lblEstado.setBackground(PANEL);
        lblEstado.setOpaque(true);
        lblEstado.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));

        lblPuntaje.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblPuntaje.setForeground(Color.WHITE);
        lblPuntaje.setBackground(PANEL);
        lblPuntaje.setOpaque(true);
        lblPuntaje.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));

        top.add(titulo, BorderLayout.WEST);
        top.add(lblEstado, BorderLayout.CENTER);
        top.add(lblPuntaje, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // ---------- CENTRO: TABLERO ----------
        tablero = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujarTablero((Graphics2D) g);
            }
        };
        tablero.setPreferredSize(new Dimension(560, 560));
        tablero.setMinimumSize(new Dimension(560, 560));
        tablero.setBackground(TABLERO_A);
        tablero.setBorder(BorderFactory.createLineBorder(new Color(55, 65, 81), 2));
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(FONDO);
        centro.add(tablero);
        add(centro, BorderLayout.CENTER);

        // ---------- DERECHA - SIN CONTROLES, EFECTOS MEJORADO ----------
        JPanel derecha = new JPanel();
        derecha.setLayout(new BoxLayout(derecha, BoxLayout.Y_AXIS));
        derecha.setBackground(FONDO);
        derecha.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 14));
        derecha.setPreferredSize(new Dimension(300, 0));
        derecha.setMinimumSize(new Dimension(300, 0));
        derecha.setMaximumSize(new Dimension(300, Integer.MAX_VALUE));

        // Efectos como píldoras - ya no se cortan
        JPanel pEfectos = panelTitulo("Efectos activos");
        pEfectos.setMaximumSize(new Dimension(300, 160));
        pEfectos.setAlignmentX(Component.LEFT_ALIGNMENT);

        pillPuntos = crearPill(lblEfectoPuntos, new Color(245, 197, 0));
        pillVel = crearPill(lblEfectoVel, new Color(59, 130, 246));

        pEfectos.add(espacio(10));
        pEfectos.add(pillPuntos);
        pEfectos.add(espacio(8));
        pEfectos.add(pillVel);
        pEfectos.add(espacio(10));
        derecha.add(pEfectos);
        derecha.add(espacio(12));

        JPanel pLeyenda = panelTitulo("Leyenda de comidas");
        pLeyenda.setMaximumSize(new Dimension(300, 170));
        pLeyenda.setAlignmentX(Component.LEFT_ALIGNMENT);
        pLeyenda.add(espacio(8));
        pLeyenda.add(filaColor(Color.RED, "Normal  (+10 pts)"));
        pLeyenda.add(filaColor(new Color(245, 197, 0), "Puntuación x2"));
        pLeyenda.add(filaColor(new Color(59, 130, 246), "Velocidad"));
        pLeyenda.add(espacio(8));
        derecha.add(pLeyenda);

        add(derecha, BorderLayout.EAST);

        // ---------- ABAJO ----------
        JPanel abajo = new JPanel(new BorderLayout());
        abajo.setBackground(PANEL);
        abajo.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        botones.setBackground(PANEL);
        botones.add(botonPro("▶ Iniciar", new Color(16, 185, 129), e -> {
            partida.iniciar();
            arrancarTimer();
        }));
        botones.add(botonPro("⏸ Pausar", new Color(245, 158, 11), e -> partida.pausar()));
        botones.add(botonPro("▶ Reanudar", new Color(59, 130, 246), e -> {
            partida.reanudar();
            arrancarTimer();
        }));
        botones.add(botonPro("↺ Reiniciar", new Color(107, 114, 128), e -> {
            partida.reiniciar();
            tablero.repaint();
        }));
        abajo.add(botones, BorderLayout.WEST);

        JPanel ubicar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        ubicar.setBackground(PANEL);
        ubicar.add(labelBlanco("Tipo:"));
        ubicar.add(cbTipo);
        ubicar.add(labelBlanco("X:"));
        ubicar.add(txtX);
        ubicar.add(labelBlanco("Y:"));
        ubicar.add(txtY);
        ubicar.add(botonPro("Ubicar comida", new Color(139, 92, 246), e -> ubicarComida()));
        ubicar.add(botonPro("Aleatoria", new Color(31, 41, 55), e -> {
            partida.generarComidaAleatoria();
            lblMensaje.setText("✓ Comida generada aleatoriamente");
            tablero.repaint();
        }));
        abajo.add(ubicar, BorderLayout.EAST);

        lblMensaje.setForeground(new Color(209, 213, 219));
        lblMensaje.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblMensaje.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        abajo.add(lblMensaje, BorderLayout.SOUTH);
        add(abajo, BorderLayout.SOUTH);

        configurarTeclado();

        // --- ARREGLO VELOCIDAD: actualiza delay en cada tick ---
        timer = new Timer(160, e -> {
            partida.tick();
            ((Timer) e.getSource()).setDelay(partida.getIntervaloMs());
            tablero.repaint();
            actualizarEfectos();
        });

        pack();
        setMinimumSize(new Dimension(1050, 780)); // <-- CAMBIA AQUÍ
        setSize(1050, 780);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------- DIBUJAR ----------
    private void dibujarTablero(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int cell = 28;

        for (int y = 0; y < Partida.ALTO; y++) {
            for (int x = 0; x < Partida.ANCHO; x++) {
                g.setColor((x + y) % 2 == 0 ? TABLERO_A : TABLERO_B);
                g.fillRect(x * cell, y * cell, cell, cell);
            }
        }

        Comida c = partida.getComida();
        if (c != null) {
            Color base = colorComida(c.getTipo());
            int cx = c.getX() * cell + cell / 2;
            int cy = c.getY() * cell + cell / 2;
            g.setColor(new Color(base.getRed(), base.getGreen(), base.getBlue(), 60));
            g.fillOval(cx - 12, cy - 12, 24, 24);
            g.setColor(base);
            g.fillOval(cx - 8, cy - 8, 16, 16);
            g.setColor(Color.WHITE);
            g.fillOval(cx - 5, cy - 6, 5, 5);
        }

        List<int[]> cuerpo = partida.getSerpiente().getCuerpo();
        Direccion dir = partida.getDireccion();
        for (int i = cuerpo.size() - 1; i >= 0; i--) {
            int[] p = cuerpo.get(i);
            int x = p[0] * cell;
            int y = p[1] * cell;
            if (i == 0) {
                g.setColor(VERDE_HEAD);
                g.fillRoundRect(x + 1, y + 1, cell - 2, cell - 2, 10, 10);
                g.setColor(Color.WHITE);
                int ex1 = 0, ey1 = 0, ex2 = 0, ey2 = 0;
                if (dir == Direccion.DERECHA) {
                    ex1 = 16;
                    ey1 = 7;
                    ex2 = 16;
                    ey2 = 17;
                }
                if (dir == Direccion.IZQUIERDA) {
                    ex1 = 6;
                    ey1 = 7;
                    ex2 = 6;
                    ey2 = 17;
                }
                if (dir == Direccion.ARRIBA) {
                    ex1 = 7;
                    ey1 = 6;
                    ex2 = 17;
                    ey2 = 6;
                }
                if (dir == Direccion.ABAJO) {
                    ex1 = 7;
                    ey1 = 16;
                    ex2 = 17;
                    ey2 = 16;
                }
                g.fillOval(x + ex1, y + ey1, 6, 6);
                g.fillOval(x + ex2, y + ey2, 6, 6);
                g.setColor(Color.BLACK);
                g.fillOval(x + ex1 + 2, y + ey1 + 2, 3, 3);
                g.fillOval(x + ex2 + 2, y + ey2 + 2, 3, 3);
            } else {
                g.setColor(i % 2 == 0 ? VERDE_BODY : new Color(45, 190, 135));
                g.fillRoundRect(x + 3, y + 3, cell - 6, cell - 6, 8, 8);
            }
        }
    }

    private Color colorComida(TipoComida t) {
        return switch (t) {
            case NORMAL -> Color.RED;
            case PUNTUACION_DOBLE -> new Color(245, 197, 0);
            case VELOCIDAD -> new Color(59, 130, 246);
        };
    }

    private void ubicarComida() {
        try {
            int x = Integer.parseInt(txtX.getText().trim());
            int y = Integer.parseInt(txtY.getText().trim());
            if (x < 0 || x >= Partida.ANCHO || y < 0 || y >= Partida.ALTO) {
                lblMensaje
                        .setText("✗ X debe ser 0 a " + (Partida.ANCHO - 1) + " y Y debe ser 0 a " + (Partida.ALTO - 1));
                JOptionPane.showMessageDialog(this,
                        "Coordenadas fuera del tablero.\nX: 0 a " + (Partida.ANCHO - 1) + "\nY: 0 a "
                                + (Partida.ALTO - 1),
                        "Coordenada inválida", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (partida.getSerpiente().ocupa(x, y)) {
                lblMensaje.setText("✗ No puedes poner comida encima de la serpiente");
                JOptionPane.showMessageDialog(this, "Esa casilla está ocupada por la serpiente.",
                        "Casilla ocupada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            TipoComida t = (TipoComida) cbTipo.getSelectedItem();
            partida.colocarComida(t, x, y);
            lblMensaje.setText("✓ Comida ubicada en (" + x + ", " + y + ") correctamente");
            tablero.repaint();
        } catch (NumberFormatException ex) {
            lblMensaje.setText("✗ X / Y inválidos, solo números");
        } catch (Exception ex) {
            lblMensaje.setText("✗ Error al ubicar comida");
        }
    }

    private void arrancarTimer() {
        timer.setDelay(partida.getIntervaloMs());
        timer.start();
    }

    private void actualizarEfectos() {
        String d = partida.getDescripcionEfectos();
        boolean x2 = d.contains("x2");
        boolean vel = d.contains("Velocidad");

        lblEfectoPuntos.setText(x2 ? "⚡ x2 Puntos  ·  ON" : "⚡ x2 Puntos  ·  OFF");
        lblEfectoVel.setText(vel ? "⚡ Velocidad  ·  ON" : "⚡ Velocidad  ·  OFF");

        pillPuntos.setBackground(x2 ? new Color(120, 90, 0) : new Color(55, 65, 81));
        pillVel.setBackground(vel ? new Color(30, 64, 175) : new Color(55, 65, 81));
        lblEfectoPuntos.setForeground(x2 ? new Color(253, 224, 71) : new Color(156, 163, 175));
        lblEfectoVel.setForeground(vel ? new Color(147, 197, 253) : new Color(156, 163, 175));
    }

    private void configurarTeclado() {
        JComponent panel = (JComponent) getContentPane();
        InputMap input = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap action = panel.getActionMap();
        input.put(KeyStroke.getKeyStroke("UP"), "arriba");
        input.put(KeyStroke.getKeyStroke("DOWN"), "abajo");
        input.put(KeyStroke.getKeyStroke("LEFT"), "izquierda");
        input.put(KeyStroke.getKeyStroke("RIGHT"), "derecha");
        input.put(KeyStroke.getKeyStroke("SPACE"), "pausa");
        action.put("arriba", accionDireccion(Direccion.ARRIBA));
        action.put("abajo", accionDireccion(Direccion.ABAJO));
        action.put("izquierda", accionDireccion(Direccion.IZQUIERDA));
        action.put("derecha", accionDireccion(Direccion.DERECHA));
        action.put("pausa", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (partida.getNombreEstado().equals("JUGANDO"))
                    partida.pausar();
                else
                    partida.reanudar();
            }
        });
    }

    private AbstractAction accionDireccion(Direccion d) {
        return new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                partida.cambiarDireccion(d);
                tablero.repaint();
            }
        };
    }

    @Override
    public void onPuntajeCambiado(int p) {
        lblPuntaje.setText("Puntaje: " + p + "  |  Longitud: " + partida.getLongitud());
    }

    @Override
    public void onComidaComida(TipoComida t, int pts) {
        lblMensaje.setText("✓ Comiste " + t + " (+" + pts + " pts)");
    }

    @Override
    public void onEstadoCambiado(String e) {
        lblEstado.setText(e);
        if (e.equals("TERMINADO") || e.equals("PAUSADO"))
            timer.stop();
    }

    @Override
    public void onJuegoTerminado(int p) {
        JOptionPane.showMessageDialog(this, "Game Over! Puntaje: " + p);
    }

    // ---------- HELPERS UI ----------
    private JPanel panelTitulo(String t) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(PANEL);
        p.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JLabel l = new JLabel(t);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setForeground(Color.WHITE);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
        return p;
    }

    // Píldora de efecto - no se corta porque tiene ancho fijo
    private JPanel crearPill(JLabel label, Color color) {
        JPanel pill = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        pill.setBackground(new Color(55, 65, 81));
        pill.setMaximumSize(new Dimension(276, 38));
        pill.setPreferredSize(new Dimension(276, 38));
        pill.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(new Color(156, 163, 175));
        pill.add(label);
        return pill;
    }

    private JPanel filaColor(Color c, String txt) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        p.setBackground(PANEL);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel cuadro = new JLabel("   ");
        cuadro.setOpaque(true);
        cuadro.setBackground(c);
        p.add(cuadro);
        p.add(labelBlanco(txt));
        return p;
    }

    private JLabel labelBlanco(String t) {
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return l;
    }

    private Component espacio(int h) {
        return Box.createVerticalStrut(h);
    }

    private JButton botonPro(String t, Color bg, java.awt.event.ActionListener a) {
        JButton b = new JButton(t);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));
        b.addActionListener(a);
        return b;
    }
}