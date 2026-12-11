
package picture.my;

import java.awt.*;

public class sky {

    private int height;
    private Color topColor;
    private Color bottomColor;

    public sky(int height, Color topColor, Color bottomColor) {
        this.height = height;
        this.topColor = topColor;
        this.bottomColor = bottomColor;
    }

    public void draw(Graphics2D g, int width) {

        GradientPaint gr = new GradientPaint(
                0, 0, topColor,
                0, 340, bottomColor
        );

        g.setPaint(gr);
        g.fillRect(0, 0, width, height);
    }
}
