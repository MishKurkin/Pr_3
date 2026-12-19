package practice05.task4;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/** Вызывается таймером и переключает кадр. */
public class FrameTimerListener implements ActionListener {
    private final AnimationPanel panel;

    public FrameTimerListener(AnimationPanel panel) {
        this.panel = panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.nextFrame();
    }
}
