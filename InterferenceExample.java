import java.util.concurrent.atomic.AtomicInteger;

public class InterferenceExample {
    private static final int TOTAL = 100_000_000;
    private final int mode;
    private final AtomicInteger atomicCount = new AtomicInteger();
    private int count;

    InterferenceExample(int mode) {
        this.mode = mode;
    }

    void increment() {
        if (mode == 1) {
            atomicCount.incrementAndGet();
        } else {
            // Оба потока используют один и тот же объект
            synchronized (this) {
                count++;
            }
        }
    }

    void start() throws InterruptedException {
        int half = TOTAL / 2;
        InterferenceThread first = new InterferenceThread(this, half);
        InterferenceThread second = new InterferenceThread(this, TOTAL - half);

        first.start();
        second.start();

        // Смотрим результат, когда оба потока закончили работу
        first.join();
        second.join();

        int result = mode == 1 ? atomicCount.get() : count;
        System.out.println("Ожидалось: " + TOTAL);
        System.out.println("Получилось: " + result);
    }
}
