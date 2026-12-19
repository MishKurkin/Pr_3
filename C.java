package statics.task3;

import statics.circle.Circle;

/**
 * Задание 3: исправленная программа.
 * Было: из статического main вызывался метод экземпляра method1(),
 * а статический method2() обращался к переменной экземпляра c.
 */
public class C {
    Circle c = new Circle();

    public static void main(String[] args) {
        C object = new C();   // исправление 1: метод экземпляра вызываем через объект
        object.method1();
    }

    public void method1() {
        method2();
    }

    public void method2() {   // исправление 2: убрано static
        System.out.println("What is area " + c.getArea());
    }
}
