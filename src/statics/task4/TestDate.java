package statics.task4;

/**
 * Задание 4: исправленная программа.
 * Было: new java.util.Date[10] создаёт массив ссылок, равных null,
 * поэтому dates[0].toString() вызывал NullPointerException.
 */
public class TestDate {
    public static void main(String[] args) {
        java.util.Date[] dates = new java.util.Date[10];

        // исправление: создаём объект для каждого элемента массива
        for (int i = 0; i < dates.length; i++) {
            dates[i] = new java.util.Date();
        }

        System.out.println(dates[0]);
        System.out.println(dates[0].toString());
    }
}
