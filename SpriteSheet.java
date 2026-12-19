package practice05.task4;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/** Картинка, состоящая из нескольких кадров одинаковой ширины, расположенных в ряд. */
public class SpriteSheet {
    private final BufferedImage[] frames;

    public SpriteSheet(String path, int frameCount) throws IOException {
        File file = new File(path);
        if (!file.isFile()) {
            throw new IOException("Файл не найден: " + path);
        }
        BufferedImage sheet = ImageIO.read(file);
        if (sheet == null) {
            throw new IOException("Формат файла не поддерживается: " + path);
        }
        if (frameCount < 1 || frameCount > sheet.getWidth()) {
            throw new IOException("Неверное количество кадров: " + frameCount);
        }
        int frameWidth = sheet.getWidth() / frameCount;
        frames = new BufferedImage[frameCount];
        for (int i = 0; i < frameCount; i++) {
            frames[i] = sheet.getSubimage(i * frameWidth, 0, frameWidth, sheet.getHeight());
        }
    }

    public int getFrameCount() {
        return frames.length;
    }

    public BufferedImage getFrame(int index) {
        return frames[index];
    }
}
