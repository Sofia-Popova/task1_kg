package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

public class Mountain {

    private double x;
    private double y;
    private double width;
    private double height;
    private Color lightColor;
    private Color darkColor;
    private Color snowLight;
    private Color snowDark;

    public Mountain(double x, double y,
                    double width, double height) {

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        this.lightColor = new Color(87, 105, 142);
        this.darkColor = new Color(69, 79, 99);
        this.snowLight = new Color(235, 231, 211);
        this.snowDark = new Color(180, 195, 205);
    }

    public void draw(Graphics2D g) {

        //левая грань
        Polygon lightSide = new Polygon();

        lightSide.addPoint((int)(x - width / 2), (int)(y + height));
        lightSide.addPoint((int)x, (int)y);
        lightSide.addPoint((int)x, (int)(y + height));

        //правая грань
        Polygon darkSide = new Polygon();

        darkSide.addPoint((int)x, (int)y);
        darkSide.addPoint((int)(x + width / 2), (int)(y + height));
        darkSide.addPoint((int)x, (int)(y + height));

        g.setColor(darkColor);
        g.fillPolygon(lightSide);

        g.setColor(lightColor);
        g.fillPolygon(darkSide);

        // Левая часть снежной вершины
        Polygon snowLeft = new Polygon();

        snowLeft.addPoint((int)x, (int)y);
        snowLeft.addPoint((int)(x - width * 0.21), (int)(y + height * 0.42));
        snowLeft.addPoint((int)(x - width * 0.12), (int)(y + height * 0.34));
        snowLeft.addPoint((int)(x - width * 0.08), (int)(y + height * 0.42));
        snowLeft.addPoint((int)x, (int)(y + height * 0.28));

        g.setColor(snowLight);
        g.fillPolygon(snowLeft);

        // Правая часть снежной вершины
        Polygon snowRight = new Polygon();

        snowRight.addPoint((int)x, (int)y);
        snowRight.addPoint((int)(x + width * 0.21), (int)(y + height * 0.42));
        snowRight.addPoint((int)(x + width * 0.12), (int)(y + height * 0.34));
        snowRight.addPoint((int)(x + width * 0.08), (int)(y + height * 0.42));
        snowRight.addPoint((int)x, (int)(y + height * 0.28));

        g.setColor(snowDark);
        g.fillPolygon(snowRight);
    }
}