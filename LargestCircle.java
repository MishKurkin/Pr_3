package statics.task5;

import statics.circle.Circle;

/** Задание 5: массив кругов и поиск круга с наибольшей площадью. */
public class LargestCircle {
    public static void main(String[] args) {
        Circle[] circles = createCircleArray(10);
        printCircleArray(circles);

        Circle largest = findLargest(circles);
        System.out.println("-----------------------------------------");
        System.out.printf("Круг с самой большой площадью: радиус %.2f, площадь %.2f%n",
                largest.getRadius(), largest.getArea());
        System.out.println("Всего создано объектов Circle: " + Circle.getNumberOfObjects());
    }

    /** Создаёт массив кругов со случайными радиусами от 0 до 100 */
    public static Circle[] createCircleArray(int size) {
        Circle[] circles = new Circle[size];
        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(Math.random() * 100);
        }
        return circles;
    }

    public static void printCircleArray(Circle[] circles) {
        System.out.println("№\tРадиус\tПлощадь");
        for (int i = 0; i < circles.length; i++) {
            System.out.printf("%d\t%.2f\t%.2f%n",
                    i + 1, circles[i].getRadius(), circles[i].getArea());
        }
    }

    /** Возвращает круг с наибольшей площадью. Массив не должен быть пустым. */
    public static Circle findLargest(Circle[] circles) {
        Circle largest = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > largest.getArea()) {
                largest = circles[i];
            }
        }
        return largest;
    }
}
