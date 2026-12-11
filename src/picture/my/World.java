package picture.my;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;
import java.awt.Color;

public class World implements Updatable, Drawable {

    private int width;
    private int height;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    private Mountain mountain1;
    private Mountain mountain2;
    private Mountain mountain3;
    private Sea sea;
    private Sun sun;
    private RocksFirst rocksFirst;
    private RocksSecond rocksSecond;
    private RocksThird rocksThird;
    private Lighthouse lighthouse;
    private SunReflection sunReflection;
    private boat boat;
    private Bird bird1;
    private Bird bird2;
    private Bird bird3;
    private List<Cloud> clouds = new ArrayList<>();
    private static final Random rnd = new Random();
    private sky sky;

    private void generateClouds(int n, int left,
                                int top, int right,
                                int bottom) {

        double dx = (right - left) / (n + 1.0);

        for (int i = 0; i < n; i++) {
            double x = left + dx * (i + 1);
            x += (rnd.nextDouble() * 2 - 1) * dx / 4;

            double y = top + rnd.nextDouble() * (bottom - top);

            int horSize = (int) (dx / 3);
            int verSize = horSize / 3;

            clouds.add(new Cloud(x, y, horSize, verSize));
        }
    }

    public World(int width, int height) {
        this.width = width;
        this.height = height;

        sky = new sky(310, new Color(35, 65, 110), new Color(234, 102, 75));

        generateClouds(3, 0, 30, width, 200);

        bird1 = new Bird(440, 145, 20);
        bird2 = new Bird(500, 130, 30);
        bird3 = new Bird(550, 160, 14);

        mountain1 = new Mountain(350, 320, 150, 100 + rnd.nextInt(61));
        mountain2 = new Mountain(200, 320, 300, 140 + rnd.nextInt(81));
        mountain3 = new Mountain(20, 320, 300, 160 + rnd.nextInt(81));

        sea = new Sea(width, height, 350);
        sun = new Sun(450, 220, 110);
        boat = new boat(100, 400, 1.3);

        rocksFirst = new RocksFirst(width, height, 0, 0, 1.0);
        rocksSecond = new RocksSecond(width, height, 0, 0, 1.0);
        rocksThird = new RocksThird(width, height, 0, 0, 1.0);
        lighthouse = new Lighthouse(width, height, 0, 0, 0.82);
        sunReflection = new SunReflection(width, height, 0, 0, 1.0);
    }

    @Override
    public void update(double dt) {
        boat.update(dt);
        lighthouse.update(dt);

        List<Cloud> toRemove = new ArrayList<>();

        for (Cloud cloud : clouds) {
            cloud.update(dt);

            if (cloud.isOutsideLeft()) {
                toRemove.add(cloud);
            }
        }

        clouds.removeAll(toRemove);

        for (int i = 0; i < toRemove.size(); i++) {
            generateClouds(1, width, 30, width + width / 2, 200);
        }
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {

        sky.draw(g, sc);
        sun.draw(g, sc);

        for (Cloud cloud : clouds) {
            cloud.draw(g, sc);
        }

        bird1.draw(g, sc);
        bird2.draw(g, sc);
        bird3.draw(g, sc);

        sea.drawHorizon(g, sc);

        mountain1.draw(g, sc);
        mountain2.draw(g, sc);
        mountain3.draw(g, sc);

        sea.draw(g, sc);
        sunReflection.draw(g, sc);
        rocksThird.draw(g, sc);
        lighthouse.draw(g, sc);
        boat.draw(g, sc);
        rocksFirst.draw(g, sc);
        rocksSecond.draw(g, sc);
    }
}
