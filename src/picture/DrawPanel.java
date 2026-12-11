
package picture;

import picture.my.World;
import picture.my.Updatable;
import picture.my.UpdateManager;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private World w;
    private UpdateManager updateManager;

    public DrawPanel() {
        w = new World(800, 600);

        updateManager = new UpdateManager(16, new Updatable() {
            @Override
            public void update(double dt) {
                w.update(dt);
                repaint();
            }
        });

        updateManager.start();
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);

        Graphics2D g = (Graphics2D) gr;
        w.draw(g);
    }
}
