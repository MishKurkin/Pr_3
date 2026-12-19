package practice05.task2;

import java.awt.Color;
import java.awt.Graphics;

public class Circle extends Shape {
    private final int diameter;

    public Circle(Color color, int x, int y, int diameter) {
        super(color, x, y);
        this.diameter = diameter;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        g.fillOval(getX(), getY(), diameter, diameter);
    }
}
