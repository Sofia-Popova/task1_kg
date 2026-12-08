package picture;

import picture.my.World;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private World w;

    public DrawPanel (){
        w = new World(800, 600);
    }

    @Override
    protected void paintComponent(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;
        g.setBackground(Color.WHITE);
        g.clearRect(0, 0, getWidth(), getHeight());
        w.draw(g);
    }
}
