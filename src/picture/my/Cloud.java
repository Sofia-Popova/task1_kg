package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud implements Updatable {

    private double x;
    private double y;
    private int horSize;
    private int vertSize;
    private Color c;
    private double speed;

    public Cloud(double x, double y, int horSize, int vertSize) {

        this.x = x;
        this.y = y;
        this.horSize = horSize;
        this.vertSize = vertSize;
        this.c = new Color(218, 217, 217);
        this.speed = 20 + Math.random() * 20;
    }

    @Override
    public void update(double dt) {
        x -= speed * dt;
    }

    public void draw(Graphics2D g) {
        g.setColor(c);
        g.fillOval((int)(x - horSize / 2), (int)(y - vertSize), horSize, vertSize);
        g.fillOval((int)(x - horSize * 5 / 6), (int)(y - vertSize / 2), horSize, vertSize);
        g.fillOval((int)(x - horSize / 6), (int)(y - vertSize / 2), horSize, vertSize);
    }

    public boolean isOutsideLeft() {
        return x + horSize * 5.0 / 6 < 0;
    }
}