package picture.my;

import java.awt.Graphics2D;

public class World {
    private int width;
    private int height;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public World(int width, int height){
        this.width = width;
        this.height = height;
    }
    private sky sky = new sky();

    public void draw(Graphics2D g){
        sky.draw(g, width);
    }
}
