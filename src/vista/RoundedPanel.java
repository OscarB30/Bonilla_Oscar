package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * JPanel personalizado que dibuja un fondo con esquinas redondeadas.
 */
public class RoundedPanel extends JPanel {
    private int cornerRadius = 20; // Radio del redondeo

    public RoundedPanel(LayoutManager layout, int radius) {
        super(layout);
        this.cornerRadius = radius;
        setOpaque(false); // Necesario para que el fondo pintado sea visible
    }

    public RoundedPanel(int radius) {
        this(new FlowLayout(), radius);
    }

    public RoundedPanel() {
        this(new FlowLayout(), 20); // Valor por defecto
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Dimension ar = getSize();
        Graphics2D g2 = (Graphics2D) g;

        // Suaviza los bordes
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibuja el rectángulo redondeado
        g2.setColor(getBackground()); // Usa el color de fondo del panel
        g2.fill(new RoundRectangle2D.Float(0, 0, ar.width - 1, ar.height - 1, cornerRadius, cornerRadius));
    }

    @Override
    public void setBackground(Color bg) {
        // Al cambiar el color de fondo, repinta el componente para aplicar el cambio
        Color oldColor = getBackground();
        super.setBackground(bg);
        if (oldColor != null && !oldColor.equals(bg)) {
            repaint();
        }
    }
}