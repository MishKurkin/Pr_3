package practice05.task2;

import java.awt.Color;
import java.awt.Graphics;

/** Абстрактная фигура: описывает общие свойства - цвет и позицию. */
public abstract class Shape {
    private final Color color;
    private final int x;
    private final int y;

    protected Shape(Color color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public Color getColor() {
        return color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /** Рисует фигуру. Каждый наследник делает это по-своему. */
    public abstract void draw(Graphics g);
}
