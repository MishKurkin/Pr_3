package statics.circle;

/** Круг. Используется в заданиях 3 и 5. */
public class Circle {
    /** Радиус круга */
    private final double radius;

    /** Количество созданных объектов */
    private static int numberOfObjects = 0;

    /** Создаёт круг с радиусом, равным 1 */
    public Circle() {
        this(1.0);
    }

    /** Создаёт круг с указанным радиусом */
    public Circle(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус не может быть отрицательным");
        }
        this.radius = radius;
        numberOfObjects++;
    }

    public double getRadius() {
        return radius;
    }

    /** Возвращает площадь круга */
    public double getArea() {
        return radius * radius * Math.PI;
    }

    /** Возвращает количество созданных объектов */
    public static int getNumberOfObjects() {
        return numberOfObjects;
    }
}
