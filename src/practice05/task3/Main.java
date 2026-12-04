package practice05.task3;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.swing.JFrame;

/** Путь к картинке передаётся в аргументах командной строки. */
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Использование: java practice05.task3.Main <путь к картинке>");
            System.exit(1);
        }
        // Если путь содержит пробелы и передан без кавычек, склеиваем аргументы
        String path = String.join(" ", args);
        try {
            BufferedImage image = ImageLoader.load(path);
            JFrame frame = new JFrame(path);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new ImagePanel(image));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
