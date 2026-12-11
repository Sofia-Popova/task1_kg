package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

public class RocksFirst implements Drawable {

    private int width;
    private int height;
    private int x;
    private int y;
    private double scale;

    private double bigRockScale = 0.55;
    private double smallRockScale = 0.65;

    private Color leftColor = new Color(83, 107, 125);
    private Color topColor = new Color(130, 149, 165);
    private Color rightColor = new Color(41, 61, 80);
    private Color foamColor = new Color(240, 244, 243);

    public RocksFirst(int width, int height, int x, int y, double scale) {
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

        drawBigRock(g2);
        drawSmallRock(g2);

        drawFrontFoamBig(g2);
        drawFrontFoamSmall(g2);

        g2.dispose();
    }

    private void drawBigRock(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(0, 25);
        g2.translate(50, 420);
        g2.scale(bigRockScale, bigRockScale);
        g2.translate(-50, -420);

        Path2D.Double left = new Path2D.Double();

        left.moveTo(100, 435);
        left.lineTo(145, 465);
        left.lineTo(155, 560);
        left.lineTo(65, 560);
        left.closePath();

        g2.setColor(leftColor);
        g2.fill(left);

        Path2D.Double top = new Path2D.Double();

        top.moveTo(100, 435);
        top.lineTo(175, 420);
        top.lineTo(220, 465);
        top.lineTo(145, 465);
        top.closePath();

        g2.setColor(topColor);
        g2.fill(top);

        Path2D.Double right = new Path2D.Double();

        right.moveTo(145, 465);
        right.lineTo(220, 465);
        right.lineTo(235, 555);
        right.lineTo(155, 560);
        right.closePath();

        g2.setColor(rightColor);
        g2.fill(right);

        g2.dispose();
    }

    private void drawSmallRock(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(0, 25);
        g2.translate(175, 490);
        g2.scale(smallRockScale, smallRockScale);
        g2.translate(-175, -490);

        Path2D.Double left = new Path2D.Double();

        left.moveTo(198, 500);
        left.lineTo(230, 515);
        left.lineTo(240, 575);
        left.lineTo(185, 575);
        left.closePath();

        g2.setColor(leftColor);
        g2.fill(left);

        Path2D.Double top = new Path2D.Double();

        top.moveTo(198, 500);
        top.lineTo(245, 490);
        top.lineTo(270, 515);
        top.lineTo(230, 515);
        top.closePath();

        g2.setColor(topColor);
        g2.fill(top);

        Path2D.Double right = new Path2D.Double();

        right.moveTo(230, 515);
        right.lineTo(270, 515);
        right.lineTo(285, 570);
        right.lineTo(240, 575);
        right.closePath();

        g2.setColor(rightColor);
        g2.fill(right);

        g2.dispose();
    }

    private void drawFrontFoamBig(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(-8, -8);

        g2.setColor(foamColor);

        Path2D.Double foam = new Path2D.Double();

        foam.moveTo(55, 520);
        foam.curveTo(65, 514, 78, 518, 90, 521);
        foam.curveTo(110, 526, 130, 522, 145, 517);
        foam.curveTo(155, 514, 163, 518, 165, 522);

        foam.curveTo(160, 529, 148, 532, 135, 532);
        foam.curveTo(110, 534, 85, 531, 70, 528);
        foam.curveTo(62, 527, 57, 524, 55, 520);

        foam.closePath();

        g2.fill(foam);
        g2.dispose();
    }

    private void drawFrontFoamSmall(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(-10, -8);

        g2.setColor(foamColor);

        Path2D.Double foam = new Path2D.Double();

        foam.moveTo(180, 569);
        foam.curveTo(188, 565, 198, 568, 208, 571);
        foam.curveTo(222, 575, 240, 568, 252, 566);
        foam.curveTo(260, 565, 265, 569, 267, 573);

        foam.curveTo(260, 579, 248, 581, 235, 581);
        foam.curveTo(215, 583, 195, 579, 185, 575);
        foam.curveTo(182, 574, 180, 572, 180, 569);

        foam.closePath();

        g2.fill(foam);
        g2.dispose();
    }
}
