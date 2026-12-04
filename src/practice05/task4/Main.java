package practice05.task4;

import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.Timer;

/**
 * Аргументы (необязательные): путь к картинке с кадрами и количество кадров.
 * Без аргументов используется resources/sprite.png из 8 кадров.
 */
public class Main {
    private static final String DEFAULT_PATH = "resources/sprite.png";
    private static final int DEFAULT_FRAMES = 8;
    private static final int DELAY_MS = 100;

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : DEFAULT_PATH;
        try {
            int frameCount = args.length > 1 ? Integer.parseInt(args[1]) : DEFAULT_FRAMES;
            AnimationPanel panel = new AnimationPanel(new SpriteSheet(path, frameCount));

            JFrame frame = new JFrame("Animation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            new Timer(DELAY_MS, new FrameTimerListener(panel)).start();
        } catch (NumberFormatException e) {
            System.err.println("Количество кадров должно быть целым числом.");
            System.exit(1);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
