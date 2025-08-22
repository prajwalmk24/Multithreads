
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicExample {

    static class Counter {
        // int value = 0;

        AtomicInteger value = new AtomicInteger(0); // Thread-safe atomic counter

    }

    public static void main(String[] args) {
        Counter counter = new Counter(); // Shared mutable object

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.value.incrementAndGet();// Not thread-safe
                // counter.value++; // Not thread-safe

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                // counter.value++; // Not thread-safe
                counter.value.incrementAndGet();// Not thread-safe

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // System.out.println("Final counter value: " + counter.value.get()); // May not
        // be 2000 due to race condition

        System.err.println("value  " + counter.value);
    }
}
