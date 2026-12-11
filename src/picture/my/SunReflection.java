package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;

public class SunReflection implements Drawable {

    private int width;
    private int height;
    private int x;
    private int y;
    private double scale;

    private Color color1 = new Color(255, 139, 75);
    private Color color2 = new Color(255, 119, 72);
    private Color color3 = new Color(245, 101, 75);

    public SunReflection(int width, int height, int x, int y, double scale) {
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

        g2.setColor(color1);
        g2.fill(new RoundRectangle2D.Double(
                449, 305, 108, 6, 6, 6));

        g2.setColor(color2);
        g2.fill(new RoundRectangle2D.Double(
                464, 315, 75, 6, 6, 6));

        g2.fill(new RoundRectangle2D.Double(
                476, 325, 50, 6, 6, 6));

        g2.setColor(color3);
        g2.fill(new RoundRectangle2D.Double(
                487, 335, 28, 6, 6, 6));

        g2.dispose();
    }
}
