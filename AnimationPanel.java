package practice05.task4;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

/** Панель, показывающая текущий кадр анимации. */
public class AnimationPanel extends JPanel {
    private final SpriteSheet sprites;
    private int current;

    public AnimationPanel(SpriteSheet sprites) {
        this.sprites = sprites;
        BufferedImage first = sprites.getFrame(0);
        setPreferredSize(new Dimension(
                Math.max(first.getWidth(), 250), Math.max(first.getHeight(), 250)));
        setBackground(Color.WHITE);
    }

    /** Переходит к следующему кадру (после последнего - снова к первому). */
    public void nextFrame() {
        current = (current + 1) % sprites.getFrameCount();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        BufferedImage frame = sprites.getFrame(current);
        g.drawImage(frame, (getWidth() - frame.getWidth()) / 2,
                (getHeight() - frame.getHeight()) / 2, null);
    }
}
