package practice05.task2;

import java.awt.Color;
import java.awt.Graphics;

/** Равнобедренный треугольник, вписанный в прямоугольник width x height. */
public class Triangle extends Shape {
    private final int width;
    private final int height;

    public Triangle(Color color, int x, int y, int width, int height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics g) {
        int[] xs = {getX(), getX() + width / 2, getX() + width};
        int[] ys = {getY() + height, getY(), getY() + height};
        g.setColor(getColor());
        g.fillPolygon(xs, ys, 3);
    }
}
