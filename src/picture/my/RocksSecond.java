package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

public class RocksSecond implements Drawable {

    private int width;
    private int height;
    private int x;
    private int y;
    private double scale;

    private double rockScale1 = 0.55;
    private double rockScale2 = 0.50;
    private double rockScale3 = 0.60;

    private Color leftColor = new Color(83, 107, 125);
    private Color topColor = new Color(130, 149, 165);
    private Color rightColor = new Color(41, 61, 80);
    private Color foamColor = new Color(240, 244, 243);

    public RocksSecond(int width, int height, int x, int y, double scale) {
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

        drawRockOne(g2);
        drawRockTwo(g2);
        drawRockThree(g2);

        drawFoam(g2);

        g2.dispose();
    }

    private void drawRockOne(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(500, 450);
        g2.scale(rockScale1, rockScale1);

        Path2D.Double left = new Path2D.Double();

        left.moveTo(35, 0);
        left.lineTo(75, 25);
        left.lineTo(85, 145);
        left.lineTo(10, 145);
        left.closePath();

        g2.setColor(leftColor);
        g2.fill(left);

        Path2D.Double top = new Path2D.Double();

        top.moveTo(35, 0);
        top.lineTo(105, -15);
        top.lineTo(140, 25);
        top.lineTo(75, 25);
        top.closePath();

        g2.setColor(topColor);
        g2.fill(top);

        Path2D.Double right = new Path2D.Double();

        right.moveTo(75, 25);
        right.lineTo(140, 25);
        right.lineTo(150, 135);
        right.lineTo(85, 145);
        right.closePath();

        g2.setColor(rightColor);
        g2.fill(right);

        g2.dispose();
    }

    private void drawRockTwo(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(570, 465);
        g2.scale(rockScale2, rockScale2);

        Path2D.Double left = new Path2D.Double();

        left.moveTo(25, 0);
        left.lineTo(65, 20);
        left.lineTo(75, 135);
        left.lineTo(5, 135);
        left.closePath();

        g2.setColor(leftColor);
        g2.fill(left);

        Path2D.Double top = new Path2D.Double();

        top.moveTo(25, 0);
        top.lineTo(85, -12);
        top.lineTo(115, 20);
        top.lineTo(65, 20);
        top.closePath();

        g2.setColor(topColor);
        g2.fill(top);

        Path2D.Double right = new Path2D.Double();

        right.moveTo(65, 20);
        right.lineTo(115, 20);
        right.lineTo(125, 125);
        right.lineTo(75, 135);
        right.closePath();

        g2.setColor(rightColor);
        g2.fill(right);

        g2.dispose();
    }

    private void drawRockThree(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(635, 445);
        g2.scale(rockScale3, rockScale3);

        Path2D.Double left = new Path2D.Double();

        left.moveTo(30, 0);
        left.lineTo(75, 25);
        left.lineTo(85, 130);
        left.lineTo(5, 130);
        left.closePath();

        g2.setColor(leftColor);
        g2.fill(left);

        Path2D.Double top = new Path2D.Double();

        top.moveTo(30, 0);
        top.lineTo(95, -15);
        top.lineTo(125, 25);
        top.lineTo(75, 25);
        top.closePath();

        g2.setColor(topColor);
        g2.fill(top);

        Path2D.Double right = new Path2D.Double();

        right.moveTo(75, 25);
        right.lineTo(125, 25);
        right.lineTo(135, 120);
        right.lineTo(85, 130);
        right.closePath();

        g2.setColor(rightColor);
        g2.fill(right);

        g2.dispose();
    }

    private void drawFoam(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(0, -20);

        g2.setColor(foamColor);

        Path2D.Double foam = new Path2D.Double();

        foam.moveTo(495, 540);
        foam.curveTo(510, 536, 530, 538, 548, 541);
        foam.curveTo(575, 545, 590, 542, 610, 539);
        foam.curveTo(630, 536, 645, 539, 660, 541);
        foam.curveTo(680, 543, 695, 539, 710, 539);
        foam.curveTo(725, 539, 740, 542, 745, 545);

        foam.curveTo(735, 550, 720, 551, 700, 550);
        foam.curveTo(680, 549, 660, 552, 640, 551);
        foam.curveTo(620, 550, 605, 553, 585, 552);
        foam.curveTo(560, 551, 540, 553, 520, 550);
        foam.curveTo(505, 548, 498, 544, 495, 540);

        foam.closePath();

        g2.fill(foam);

        g2.dispose();
    }
}
