package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;

public class Sun {
    private int x;
    private int y;
    private int size;

    public Sun(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(246, 164, 72));
        g.fillOval(x, y, size, size);
    }
}