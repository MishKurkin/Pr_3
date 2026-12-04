package statics.task1;

/** Задание 1: какие обращения к членам класса F допустимы. */
public class Main {
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        F f = new F();

        System.out.println(f.i);    // 1. допустимо
        System.out.println(f.s);    // 2. допустимо (лучше писать F.s)
        f.imethod();                // 3. допустимо
        f.smethod();                // 4. допустимо (лучше писать F.smethod())
        // System.out.println(F.i); // 5. ОШИБКА: i - переменная экземпляра
        System.out.println(F.s);    // 6. допустимо
        // F.imethod();             // 7. ОШИБКА: imethod() - метод экземпляра
        F.smethod();                // 8. допустимо

        System.out.println("Допустимы предложения 1, 2, 3, 4, 6, 8.");
        System.out.println("Недопустимы предложения 5 и 7.");
    }
}
