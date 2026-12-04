package practice05.task3;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

/** Панель с картинкой. Картинка масштабируется под окно с сохранением пропорций. */
public class ImagePanel extends JPanel {
    private static final int MAX_WIDTH = 900;
    private static final int MAX_HEIGHT = 650;

    private final BufferedImage image;

    public ImagePanel(BufferedImage image) {
        this.image = image;
        double scale = Math.min(1.0, Math.min(
                (double) MAX_WIDTH / image.getWidth(),
                (double) MAX_HEIGHT / image.getHeight()));
        setPreferredSize(new Dimension(
                (int) (image.getWidth() * scale),
                (int) (image.getHeight() * scale)));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        double scale = Math.min(
                (double) getWidth() / image.getWidth(),
                (double) getHeight() / image.getHeight());
        int width = (int) (image.getWidth() * scale);
        int height = (int) (image.getHeight() * scale);
        g.drawImage(image, (getWidth() - width) / 2, (getHeight() - height) / 2,
                width, height, null);
    }
}
