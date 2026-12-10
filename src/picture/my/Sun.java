package picture.my;

import java.awt.Color;
import java.awt.Graphics2D;

public class Sun {

    public void draw(Graphics2D g) {
        g.setColor(new Color(246, 164, 72));
        g.fillOval(450, 220, 110, 110);
    }
}