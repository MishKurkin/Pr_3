package practice05.task3;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/** Загружает картинку из файла. */
public class ImageLoader {
    public static BufferedImage load(String path) throws IOException {
        File file = new File(path);
        if (!file.isFile()) {
            throw new IOException("Файл не найден: " + path);
        }
        BufferedImage image = ImageIO.read(file);
        if (image == null) {
            throw new IOException("Формат файла не поддерживается: " + path);
        }
        return image;
    }
}
