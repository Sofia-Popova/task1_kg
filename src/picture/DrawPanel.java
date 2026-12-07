package picture;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        g.drawLine(0,0, 100, 100);
    }
}
