package statics.task2;

/** Задание 2: расстановка ключевого слова static. */
public class Test {
    int count;

    // main должен быть статическим: он вызывается без создания объекта
    public static void main(String[] args) {
        Test test = new Test();
        System.out.println("count = " + test.getCount());
        System.out.println("5! = " + factorial(5));
    }

    // static НЕ нужен: метод читает переменную экземпляра count
    public int getCount() {
        return count;
    }

    // static нужен: результат зависит только от параметра n
    public static int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
