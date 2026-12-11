package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud implements Updatable, Drawable {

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

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        SizeInfo first = SizeInfo.bySize(
                x - horSize / 2.0,
                y - vertSize,
                horSize,
                vertSize
        );

        SizeInfo second = SizeInfo.bySize(
                x - horSize * 5.0 / 6,
                y - vertSize / 2.0,
                horSize,
                vertSize
        );

        SizeInfo third = SizeInfo.bySize(
                x - horSize / 6.0,
                y - vertSize / 2.0,
                horSize,
                vertSize
        );

        g.setColor(c);

        drawOval(g, sc, first);
        drawOval(g, sc, second);
        drawOval(g, sc, third);
    }

    private void drawOval(Graphics2D g, ScreenConverter sc, SizeInfo s) {
        g.fillOval(
                sc.x(s.left()),
                sc.y(s.top()),
                sc.d(s.width()),
                sc.d(s.height())
        );
    }

    public boolean isOutsideLeft() {
        return x + horSize * 5.0 / 6 < 0;
    }
}
