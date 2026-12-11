
package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

public class RocksThird implements Drawable {

    private int width;
    private int height;
    private int x;
    private int y;
    private double scale;

    private double rockScale = 0.90;
    private double bushScale = 1.0;

    private Color leftColor = new Color(83, 107, 125);
    private Color topColor = new Color(130, 149, 165);
    private Color rightColor = new Color(41, 61, 80);

    private Color bushColor = new Color(32, 78, 86);
    private Color bushDark = new Color(25, 62, 72);

    public RocksThird(int width, int height, int x, int y, double scale) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.scale = scale;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {

        Graphics2D g2 = (Graphics2D) g.create();

        double screenScale = sc.d(1000000) / 1000000.0;

        g2.translate(sc.x(0), sc.y(0));
        g2.scale(screenScale, screenScale);

        g2.scale(width / 800.0, height / 600.0);
        g2.translate(x, y);
        g2.scale(scale, scale);

        drawBush(g2);
        drawRock(g2);

        g2.dispose();
    }

    private void drawBush(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(660, 280);
        g2.scale(bushScale, bushScale);

        Path2D.Double bush = new Path2D.Double();

        bush.moveTo(0, 100);
        bush.curveTo(-15, 75, -5, 45, 20, 40);
        bush.curveTo(20, 10, 55, 0, 75, 25);
        bush.curveTo(95, -5, 130, 5, 135, 35);
        bush.curveTo(165, 35, 175, 70, 155, 95);
        bush.lineTo(0, 100);
        bush.closePath();

        g2.setColor(bushColor);
        g2.fill(bush);

        Path2D.Double shadow = new Path2D.Double();

        shadow.moveTo(85, 100);
        shadow.curveTo(95, 75, 120, 65, 155, 95);
        shadow.lineTo(155, 100);
        shadow.closePath();

        g2.setColor(bushDark);
        g2.fill(shadow);

        g2.dispose();
    }

    private void drawRock(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.scale(rockScale, rockScale);
        g2.translate(90, -5);

        Path2D.Double base = new Path2D.Double();

        base.moveTo(465, 390);
        base.lineTo(520, 365);
        base.lineTo(575, 345);
        base.lineTo(635, 350);
        base.lineTo(700, 365);
        base.lineTo(755, 385);
        base.lineTo(800, 400);
        base.lineTo(800, 435);
        base.lineTo(440, 435);
        base.closePath();

        g2.setColor(rightColor);
        g2.fill(base);

        Path2D.Double left = new Path2D.Double();

        left.moveTo(465, 390);
        left.lineTo(520, 365);
        left.lineTo(575, 345);
        left.lineTo(610, 375);
        left.lineTo(560, 435);
        left.lineTo(440, 435);
        left.closePath();

        g2.setColor(leftColor);
        g2.fill(left);

        Path2D.Double top = new Path2D.Double();

        top.moveTo(465, 390);
        top.lineTo(520, 365);
        top.lineTo(575, 345);
        top.lineTo(635, 350);
        top.lineTo(590, 385);
        top.lineTo(560, 435);

        g2.setColor(topColor);
        g2.fill(top);

        Path2D.Double middle = new Path2D.Double();

        middle.moveTo(575, 345);
        middle.lineTo(635, 350);
        middle.lineTo(700, 365);
        middle.lineTo(650, 435);
        middle.lineTo(560, 435);
        middle.lineTo(590, 385);

        g2.setColor(rightColor);
        g2.fill(middle);

        Path2D.Double right = new Path2D.Double();

        right.moveTo(635, 350);
        right.lineTo(700, 365);
        right.lineTo(755, 385);
        right.lineTo(800, 400);
        right.lineTo(800, 435);
        right.lineTo(650, 435);

        g2.setColor(leftColor);
        g2.fill(right);

        g2.dispose();
    }
}
