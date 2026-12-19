package practice05.task2;

import java.awt.Color;
import java.util.Random;

/** Создаёт случайные фигуры случайного цвета. */
public class ShapeFactory {
    private static final int MIN_SIZE = 20;
    private static final int MAX_SIZE = 100;

    private final Random random = new Random();

    /** Фигура целиком помещается в область areaWidth x areaHeight. */
    public Shape createRandom(int areaWidth, int areaHeight) {
        Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        int width = randomSize();
        int height = randomSize();
        int x = random.nextInt(areaWidth - MAX_SIZE);
        int y = random.nextInt(areaHeight - MAX_SIZE);

        switch (random.nextInt(3)) {
            case 0:
                return new Circle(color, x, y, width);
            case 1:
                return new Rectangle(color, x, y, width, height);
            default:
                return new Triangle(color, x, y, width, height);
        }
    }

    private int randomSize() {
        return MIN_SIZE + random.nextInt(MAX_SIZE - MIN_SIZE + 1);
    }
}
