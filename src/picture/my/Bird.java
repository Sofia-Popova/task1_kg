package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

public class Bird implements Drawable {

    private double x;
    private double y;
    private double size;
    private Color c;

    public Bird(double x, double y, double size) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.c = new Color(45, 50, 65);
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        Path2D.Double bird = new Path2D.Double();

        bird.moveTo(sc.x(x), sc.y(y));

        bird.curveTo(
                sc.x(x - size * 0.35), sc.y(y - size * 0.65),
                sc.x(x - size * 0.85), sc.y(y - size * 0.75),
                sc.x(x - size), sc.y(y - size * 0.35)
        );

        bird.curveTo(
                sc.x(x - size * 0.65), sc.y(y - size * 0.55),
                sc.x(x - size * 0.3), sc.y(y - size * 0.2),
                sc.x(x), sc.y(y)
        );

        bird.moveTo(sc.x(x), sc.y(y));

        bird.curveTo(
                sc.x(x + size * 0.35), sc.y(y - size * 0.65),
                sc.x(x + size * 0.35), sc.y(y - size * 0.75),
                sc.x(x + size), sc.y(y - size * 0.35)
        );

        bird.curveTo(
                sc.x(x + size * 0.65), sc.y(y - size * 0.55),
                sc.x(x + size * 0.3), sc.y(y - size * 0.2),
                sc.x(x), sc.y(y)
        );

        g.setColor(c);
        g.fill(bird);
    }
}
