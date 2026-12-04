package statics.homework2;

import java.util.Random;
import statics.stopwatch.StopWatch;

/** Домашнее задание 2: время сортировки выбором 100 000 чисел. */
public class Main {
    private static final int SIZE = 100_000;

    public static void main(String[] args) {
        int[] numbers = new Random().ints(SIZE).toArray();

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        SelectionSorter.sort(numbers);
        stopWatch.stop();

        System.out.println("Отсортировано чисел: " + SIZE);
        System.out.println("Массив упорядочен: " + (isSorted(numbers) ? "да" : "нет"));
        System.out.println("Время сортировки: " + stopWatch.getElapsedTime() + " мс");
    }

    private static boolean isSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1] > array[i]) {
                return false;
            }
        }
        return true;
    }
}
