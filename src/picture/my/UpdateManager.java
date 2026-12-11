
package picture.my;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class UpdateManager {

    private Timer t;
    private long lastTime;

    public UpdateManager(int delay, Updatable u) {

        t = new Timer(delay, new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent actionEvent) {

                long currentTime = System.currentTimeMillis();

                u.update((currentTime - lastTime) * 0.001);

                lastTime = currentTime;
            }
        });
    }

    public boolean isRunning() {
        return t.isRunning();
    }

    public void start() {
        lastTime = System.currentTimeMillis();
        t.start();
    }

    public void stop() {
        t.stop();
    }
}

