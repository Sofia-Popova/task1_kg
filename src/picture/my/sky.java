package picture.my;
import java.awt.*;

public class sky {

    public void draw(Graphics2D g, int width){

        int hor = 300;
        GradientPaint gr = new GradientPaint (
                0,0, new Color(35,65,110),
                0,340, new Color(234, 102, 75)
        );
        g.setPaint(gr);
        g.fillRect(0,0,width, hor); //закраска

        //солнце
        g.setColor(new Color(246, 164, 72));
        g.fillOval(450, 210, 110, 110);

    }

}
