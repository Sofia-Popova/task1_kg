package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud {
    private double x;
    private double y;
    private int horSize;
    private int vertSize;
    private Color c;

    public Cloud(double x, double y, int horSize, int vertSize){

        this.x = x;
        this.y = y;
        this.horSize = horSize;
        this.vertSize = vertSize;
        this.c = new Color(218, 217, 217);
    }

    public void draw(Graphics2D g){
        g.setColor(c);
        g.fillOval((int)(x - horSize / 2), (int)(y - vertSize), horSize, vertSize);
        g.fillOval((int)(x - horSize * 5 / 6), (int)(y - vertSize / 2), horSize, vertSize);
        g.fillOval((int)(x - horSize / 6), (int)(y - vertSize / 2), horSize, vertSize);

    }
}
