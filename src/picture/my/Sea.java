package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.geom.Path2D;

public class Sea implements Drawable {

    private int width;
    private int height;
    private int y;

    private Color seaColor1;
    private Color seaColor2;
    private Color seaColor3;
    private Color seaColor4;

    public Sea(int width, int height, int y) {
        this.width = width;
        this.height = height;
        this.y = y;

        this.seaColor1 = new Color(20, 55, 105);
        this.seaColor2 = new Color(54, 124, 163);
        this.seaColor3 = new Color(90, 170, 204);
        this.seaColor4 = new Color(43, 86, 147);
    }

    public void drawHorizon(Graphics2D g, ScreenConverter sc) {

        Graphics2D g2 = createGraphics(g, sc);

        g2.setColor(seaColor1);
        g2.fillRect(0, y - 43, width, height - y + 43);

        g2.dispose();
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {

        Graphics2D g2 = createGraphics(g, sc);

        Path2D.Double wave1 = new Path2D.Double();

        wave1.moveTo(0, y);

        for (int x = 0; x <= width; x++) {
            double waveY = y + 15 * Math.sin(x * 0.015);
            wave1.lineTo(x, waveY);
        }

        wave1.lineTo(width, height);
        wave1.lineTo(0, height);
        wave1.closePath();

        g2.setColor(seaColor1);
        g2.fill(wave1);

        Path2D.Double wave2 = new Path2D.Double();

        wave2.moveTo(0, y + 20);

        for (int x = 0; x <= width; x++) {
            double waveY = y + 20 + 10 * Math.sin(x * 0.012 + 1);
            wave2.lineTo(x, waveY);
        }

        wave2.lineTo(width, height);
        wave2.lineTo(0, height);
        wave2.closePath();

        g2.setColor(seaColor2);
        g2.fill(wave2);

        Path2D.Double foam = new Path2D.Double();

        foam.moveTo(170, y + 23);
        foam.curveTo(210, y, 245, y - 3, 280, y + 7);
        foam.curveTo(315, y - 7, 350, y, 385, y + 13);
        foam.curveTo(415, y + 14, 445, y + 18, 470, y + 23);
        foam.curveTo(480, y + 24, 490, y + 24, 500, y + 24);

        foam.curveTo(465, y + 29, 425, y + 28, 385, y + 22);
        foam.curveTo(345, y + 22, 310, y + 22, 270, y + 20);
        foam.curveTo(230, y + 27, 195, y + 25, 170, y + 23);

        foam.closePath();

        g2.setColor(Color.WHITE);
        g2.fill(foam);

        Path2D.Double wave3 = new Path2D.Double();

        wave3.moveTo(0, y + 70);

        for (int x = 0; x <= width; x++) {
            double waveY = y + 70 + 13 * Math.sin(x * 0.018 + 2);
            wave3.lineTo(x, waveY);
        }

        wave3.lineTo(width, height);
        wave3.lineTo(0, height);
        wave3.closePath();

        g2.setColor(seaColor3);
        g2.fill(wave3);

        Path2D.Double wave4 = new Path2D.Double();

        wave4.moveTo(0, y + 120);

        for (int x = 0; x <= width; x++) {
            double waveY = y + 120 + 10 * Math.sin(x * 0.013 + 3.5);
            wave4.lineTo(x, waveY);
        }

        wave4.lineTo(width, height);
        wave4.lineTo(0, height);
        wave4.closePath();

        g2.setColor(seaColor4);
        g2.fill(wave4);

        Path2D.Double wave3Border = new Path2D.Double();

        wave3Border.moveTo(0, y + 70);

        for (int x = 0; x <= width; x++) {
            double waveY = y + 70 + 13 * Math.sin(x * 0.018 + 2);
            wave3Border.lineTo(x, waveY);
        }

        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2.0f));
        g2.draw(wave3Border);

        g2.dispose();
    }

    private Graphics2D createGraphics(Graphics2D g, ScreenConverter sc) {

        Graphics2D g2 = (Graphics2D) g.create();

        double screenScale = sc.d(1000000) / 1000000.0;

        g2.translate(sc.x(0), sc.y(0));
        g2.scale(screenScale, screenScale);

        g2.scale(width / 800.0, height / 600.0);

        return g2;
    }
}
