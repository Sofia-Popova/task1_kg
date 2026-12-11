package picture;

import picture.my.World;
import picture.my.Updatable;
import picture.my.UpdateManager;
import picture.my.ScreenConverter;
import picture.my.ScreenConverterSimpleImpl;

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

        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }

        Graphics2D g = (Graphics2D) gr.create();

        ScreenConverter sc = new ScreenConverterSimpleImpl(
                getWidth(),
                getHeight(),
                800,
                600
        );

        w.draw(g, sc);

        g.dispose();
    }
}
