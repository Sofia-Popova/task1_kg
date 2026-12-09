package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D; //для создания плавного силуэта


public class Bird {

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


    public void draw(Graphics2D g) {
        Path2D.Double bird = new Path2D.Double();

        // левое крыло
        bird.moveTo(x, y);

        bird.curveTo(
                x - size * 0.35, y - size * 0.65,
                x - size * 0.85, y - size * 0.75,
                x - size, y - size * 0.35
        );

        bird.curveTo(
                x - size * 0.65, y - size * 0.55,
                x - size * 0.3, y - size * 0.2,
                x, y
        );

        // правое крыло
        bird.moveTo(x, y);

        bird.curveTo(
                x + size * 0.35, y - size * 0.65,
                x + size * 0.35, y - size * 0.75,
                x + size, y - size * 0.35
        );

        bird.curveTo(
                x + size * 0.65, y - size * 0.55,
                x + size * 0.3, y - size * 0.2,
                x, y
        );

        g.setColor(c);
        g.fill(bird);
    }
}

