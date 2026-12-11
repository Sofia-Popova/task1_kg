
package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

public class Mountain {

    private double x;
    private double baseY;
    private double width;
    private double height;
    private Color lightColor;
    private Color darkColor;
    private Color snowLight;
    private Color snowDark;

    public Mountain(double x, double baseY,
                    double width, double height) {

        this.x = x;
        this.baseY = baseY;
        this.width = width;
        this.height = height;

        this.lightColor = new Color(87, 105, 142);
        this.darkColor = new Color(69, 79, 99);
        this.snowLight = new Color(235, 231, 211);
        this.snowDark = new Color(180, 195, 205);
    }

    public void draw(Graphics2D g) {

        double topY = baseY - height;

        Polygon lightSide = new Polygon();

        lightSide.addPoint((int)(x - width / 2), (int)baseY);
        lightSide.addPoint((int)x, (int)topY);
        lightSide.addPoint((int)x, (int)baseY);

        Polygon darkSide = new Polygon();

        darkSide.addPoint((int)x, (int)topY);
        darkSide.addPoint((int)(x + width / 2), (int)baseY);
        darkSide.addPoint((int)x, (int)baseY);

        g.setColor(darkColor);
        g.fillPolygon(lightSide);

        g.setColor(lightColor);
        g.fillPolygon(darkSide);

        Polygon snowLeft = new Polygon();

        snowLeft.addPoint((int)x, (int)topY);
        snowLeft.addPoint((int)(x - width * 0.21), (int)(topY + height * 0.42));
        snowLeft.addPoint((int)(x - width * 0.12), (int)(topY + height * 0.34));
        snowLeft.addPoint((int)(x - width * 0.08), (int)(topY + height * 0.42));
        snowLeft.addPoint((int)x, (int)(topY + height * 0.28));

        g.setColor(snowLight);
        g.fillPolygon(snowLeft);

        Polygon snowRight = new Polygon();

        snowRight.addPoint((int)x, (int)topY);
        snowRight.addPoint((int)(x + width * 0.21), (int)(topY + height * 0.42));
        snowRight.addPoint((int)(x + width * 0.12), (int)(topY + height * 0.34));
        snowRight.addPoint((int)(x + width * 0.08), (int)(topY + height * 0.42));
        snowRight.addPoint((int)x, (int)(topY + height * 0.28));

        g.setColor(snowDark);
        g.fillPolygon(snowRight);
    }
}
