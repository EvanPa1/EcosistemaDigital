package modelo;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class GraficoEcosistema extends JPanel {
    private Map<String, Integer> datos;
    private int cicloActual;

    public void actualizarPorEspecie(Map<String, Integer> datos, int ciclo) {
        this.datos = datos;
        this.cicloActual = ciclo;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (datos == null || datos.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int margin = 60;
        int barWidth = (width - 2 * margin) / datos.size();

        int max = datos.values().stream().max(Integer::compareTo).orElse(1);

        g2.drawString("Ecosistema - Ciclo " + cicloActual, width / 2 - 80, 20);

        int x = margin;
        for (var entry : datos.entrySet()) {
            String especie = entry.getKey();
            int valor = entry.getValue();

            int barHeight = (int) ((double) valor / max * (height - 100));
            g2.setColor(new Color(100, 180, 255));
            g2.fillRect(x, height - barHeight - margin, barWidth - 10, barHeight);

            g2.setColor(Color.BLACK);
            g2.drawRect(x, height - barHeight - margin, barWidth - 10, barHeight);
            g2.drawString(especie + " (" + valor + ")", x + 5, height - 20);

            x += barWidth;
        }
    }

    public static JFrame crearVentana(GraficoEcosistema grafico) {
        JFrame frame = new JFrame("Gráfico del Ecosistema");
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(grafico);
        return frame;
    }
}
