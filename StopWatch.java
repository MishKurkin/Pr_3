package statics.stopwatch;

/** Секундомер. Время измеряется в миллисекундах. */
public class StopWatch {
    private long startTime;
    private long endTime;

    /** Инициализирует startTime текущим временем */
    public StopWatch() {
        startTime = System.currentTimeMillis();
        endTime = startTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    /** Сбрасывает startTime до текущего времени */
    public void start() {
        startTime = System.currentTimeMillis();
        endTime = startTime;
    }

    /** Присваивает endTime текущее время */
    public void stop() {
        endTime = System.currentTimeMillis();
    }

    /** Возвращает прошедшее время в миллисекундах */
    public long getElapsedTime() {
        return endTime - startTime;
    }
}
