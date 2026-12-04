package practice05.task2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;

/** Панель, на которой нарисованы случайные фигуры. */
public class ShapesPanel extends JPanel {
    private final Shape[] shapes;

    public ShapesPanel(int count, int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);

        ShapeFactory factory = new ShapeFactory();
        shapes = new Shape[count];
        for (int i = 0; i < shapes.length; i++) {
            shapes[i] = factory.createRandom(width, height);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }
}
