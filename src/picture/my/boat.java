
package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

public class boat {

    private double x;
    private double y;
    private double scale;

    public boat(double x, double y, double scale) {
        this.x = x;
        this.y = y;
        this.scale = scale;
    }

    public void draw(Graphics2D g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(x, y);
        g2.scale(scale, scale);

        // Корпус лодки
        Polygon body = new Polygon();
        body.addPoint(-35, 0);
        body.addPoint(35, 0);
        body.addPoint(23, 13);
        body.addPoint(-25, 13);

        g2.setColor(new Color(105, 57, 38));
        g2.fillPolygon(body);

        g2.setColor(new Color(65, 45, 35));
        g2.drawLine(0, 0, 0, -65);

        Polygon sail1 = new Polygon();
        sail1.addPoint(-2, -55);
        sail1.addPoint(-30, -8);
        sail1.addPoint(-2, -8);

        g2.setColor(new Color(245, 235, 210));
        g2.fillPolygon(sail1);

        Polygon sail2 = new Polygon();
        sail2.addPoint(2, -48);
        sail2.addPoint(25, -8);
        sail2.addPoint(2, -8);

        g2.setColor(new Color(220, 225, 230));
        g2.fillPolygon(sail2);

        Polygon flag = new Polygon();
        flag.addPoint(0, -65);
        flag.addPoint(20, -58);
        flag.addPoint(0, -51);

        g2.setColor(new Color(120, 45, 45));
        g2.fillPolygon(flag);

        g2.dispose();
    }
}

