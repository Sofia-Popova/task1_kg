package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.GradientPaint;

public class sky implements Drawable {

    private int height;
    private Color topColor;
    private Color bottomColor;

    public sky(int height, Color topColor, Color bottomColor) {
        this.height = height;
        this.topColor = topColor;
        this.bottomColor = bottomColor;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {

        Graphics2D g2 = (Graphics2D) g.create();

        double screenScale = sc.d(1000000) / 1000000.0;

        g2.translate(sc.x(0), sc.y(0));
        g2.scale(screenScale, screenScale);

        GradientPaint gr = new GradientPaint(
                0, 0, topColor,
                0, 340, bottomColor
        );

        g2.setPaint(gr);
        g2.fillRect(0, 0, 800, height);

        g2.dispose();
    }
}
