package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;

public class Mountain implements Drawable {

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

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {

        double topY = baseY - height;

        Polygon lightSide = new Polygon();

        lightSide.addPoint(sc.x(x - width / 2), sc.y(baseY));
        lightSide.addPoint(sc.x(x), sc.y(topY));
        lightSide.addPoint(sc.x(x), sc.y(baseY));

        Polygon darkSide = new Polygon();

        darkSide.addPoint(sc.x(x), sc.y(topY));
        darkSide.addPoint(sc.x(x + width / 2), sc.y(baseY));
        darkSide.addPoint(sc.x(x), sc.y(baseY));

        g.setColor(darkColor);
        g.fillPolygon(lightSide);

        g.setColor(lightColor);
        g.fillPolygon(darkSide);

        Polygon snowLeft = new Polygon();

        snowLeft.addPoint(sc.x(x), sc.y(topY));
        snowLeft.addPoint(sc.x(x - width * 0.21), sc.y(topY + height * 0.42));
        snowLeft.addPoint(sc.x(x - width * 0.12), sc.y(topY + height * 0.34));
        snowLeft.addPoint(sc.x(x - width * 0.08), sc.y(topY + height * 0.42));
        snowLeft.addPoint(sc.x(x), sc.y(topY + height * 0.28));

        g.setColor(snowLight);
        g.fillPolygon(snowLeft);

        Polygon snowRight = new Polygon();

        snowRight.addPoint(sc.x(x), sc.y(topY));
        snowRight.addPoint(sc.x(x + width * 0.21), sc.y(topY + height * 0.42));
        snowRight.addPoint(sc.x(x + width * 0.12), sc.y(topY + height * 0.34));
        snowRight.addPoint(sc.x(x + width * 0.08), sc.y(topY + height * 0.42));
        snowRight.addPoint(sc.x(x), sc.y(topY + height * 0.28));

        g.setColor(snowDark);
        g.fillPolygon(snowRight);
    }
}
