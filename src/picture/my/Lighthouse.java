package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

public class Lighthouse implements Updatable, Drawable {

    private int width;
    private int height;
    private int x;
    private int y;
    private double scale;
    private double time = 0;

    private Color dark = new Color(20, 39, 57);
    private Color red = new Color(190, 43, 52);
    private Color white = new Color(239, 230, 211);
    private Color yellow = new Color(255, 195, 55);
    private Color yellowLight = new Color(255, 220, 100);

    public Lighthouse(int width, int height, int x, int y, double scale) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.scale = scale;
    }

    @Override
    public void update(double dt) {
        time += dt;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {

        Graphics2D g2 = (Graphics2D) g.create();

        double screenScale = sc.d(1000000) / 1000000.0;

        g2.translate(sc.x(x), sc.y(y));
        g2.translate(sc.d(620), sc.d(325));
        g2.scale(screenScale * scale, screenScale * scale);
        g2.translate(-620, -325);

        drawBeam(g2);
        drawBase(g2);
        drawTower(g2);
        drawWindows(g2);
        drawLantern(g2);
        drawRoof(g2);
        drawDoor(g2);

        g2.dispose();
    }

    private void drawBeam(Graphics2D g) {

        double angle = (time * 0.8) % (Math.PI * 2);

        if (angle < 0.35 || angle > 2.79) {
            return;
        }

        double centerX = 620;
        double centerY = 95;
        double length = 1400;
        double beamWidth = 300;

        double endX = centerX + Math.cos(angle) * length;
        double endY = centerY + Math.sin(angle) * length;

        Path2D.Double beam = new Path2D.Double();

        beam.moveTo(centerX, centerY);
        beam.lineTo(
                endX - Math.sin(angle) * beamWidth,
                endY + Math.cos(angle) * beamWidth
        );
        beam.lineTo(
                endX + Math.sin(angle) * beamWidth,
                endY - Math.cos(angle) * beamWidth
        );
        beam.closePath();

        g.setColor(new Color(255, 235, 180, 18));
        g.fill(beam);
    }

    private void drawBase(Graphics2D g) {

        Path2D.Double base = new Path2D.Double();

        base.moveTo(548, 310);
        base.lineTo(692, 310);
        base.lineTo(692, 330);
        base.lineTo(548, 330);
        base.closePath();

        g.setColor(dark);
        g.fill(base);
    }

    private void drawTower(Graphics2D g) {

        Path2D.Double tower = new Path2D.Double();

        tower.moveTo(587, 125);
        tower.lineTo(653, 125);
        tower.lineTo(675, 315);
        tower.lineTo(565, 315);
        tower.closePath();

        g.setColor(white);
        g.fill(tower);

        Path2D.Double stripe1 = new Path2D.Double();

        stripe1.moveTo(588, 165);
        stripe1.lineTo(657, 165);
        stripe1.lineTo(662, 200);
        stripe1.lineTo(582, 200);
        stripe1.closePath();

        g.setColor(red);
        g.fill(stripe1);

        Path2D.Double stripe2 = new Path2D.Double();

        stripe2.moveTo(582, 200);
        stripe2.lineTo(662, 200);
        stripe2.lineTo(667, 235);
        stripe2.lineTo(578, 235);
        stripe2.closePath();

        g.setColor(white);
        g.fill(stripe2);

        Path2D.Double stripe3 = new Path2D.Double();

        stripe3.moveTo(578, 235);
        stripe3.lineTo(667, 235);
        stripe3.lineTo(672, 270);
        stripe3.lineTo(571, 270);
        stripe3.closePath();

        g.setColor(red);
        g.fill(stripe3);

        Path2D.Double outline = new Path2D.Double();

        outline.moveTo(587, 125);
        outline.lineTo(653, 125);
        outline.lineTo(675, 315);
        outline.lineTo(565, 315);
        outline.closePath();

        g.setColor(dark);
        g.draw(outline);
    }

    private void drawWindows(Graphics2D g) {

        int[] positions = {178, 215, 250};

        for (int windowY : positions) {

            int windowX = 611;

            RoundRectangle2D.Double frame =
                    new RoundRectangle2D.Double(
                            windowX, windowY, 12, 19, 8, 8);

            g.setColor(dark);
            g.fill(frame);

            RoundRectangle2D.Double window =
                    new RoundRectangle2D.Double(
                            windowX + 3, windowY + 3, 6, 13, 5, 5);

            g.setColor(yellow);
            g.fill(window);
        }
    }

    private void drawLantern(Graphics2D g) {

        g.setColor(dark);
        g.fillRect(576, 119, 88, 8);

        g.setColor(dark);
        g.fillRect(583, 70, 74, 51);

        for (int i = 0; i < 3; i++) {

            int windowX = 590 + i * 22;

            g.setColor(yellow);
            g.fillRect(windowX, 77, 18, 38);

            g.setColor(yellowLight);
            g.fillRect(windowX + 3, 80, 5, 32);

            g.setColor(dark);
            g.drawRect(windowX, 77, 18, 38);
        }

        g.fillRect(580, 116, 80, 5);

        g.fillRect(578, 72, 5, 53);
        g.fillRect(657, 72, 5, 53);

        g.fillRect(570, 122, 100, 5);
        g.fillRect(570, 130, 100, 4);

        g.fillRect(570, 119, 5, 13);
        g.fillRect(595, 119, 4, 13);
        g.fillRect(620, 119, 4, 13);
        g.fillRect(645, 119, 4, 13);
        g.fillRect(665, 119, 5, 13);
    }

    private void drawRoof(Graphics2D g) {

        Path2D.Double roof = new Path2D.Double();

        roof.moveTo(575, 70);
        roof.lineTo(620, 32);
        roof.lineTo(665, 70);
        roof.closePath();

        g.setColor(dark);
        g.fill(roof);

        g.fillOval(613, 23, 14, 14);
        g.fillRect(617, 35, 6, 6);
    }

    private void drawDoor(Graphics2D g) {

        RoundRectangle2D.Double frame =
                new RoundRectangle2D.Double(
                        607, 281, 26, 34, 15, 15);

        g.setColor(dark);
        g.fill(frame);

        RoundRectangle2D.Double door =
                new RoundRectangle2D.Double(
                        612, 286, 16, 29, 10, 10);

        g.setColor(yellow);
        g.fill(door);

        g.setColor(yellowLight);
        g.fillRect(615, 291, 3, 18);
    }
}
