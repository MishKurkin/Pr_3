package statics.task6;

import statics.stopwatch.StopWatch;

/** Задание 6: демонстрация работы класса StopWatch. */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        StopWatch stopWatch = new StopWatch();

        stopWatch.start();
        Thread.sleep(500); // имитация работы в течение 0,5 секунды
        stopWatch.stop();

        System.out.println("startTime = " + stopWatch.getStartTime());
        System.out.println("endTime   = " + stopWatch.getEndTime());
        System.out.println("Прошло " + stopWatch.getElapsedTime() + " мс");
    }
}
