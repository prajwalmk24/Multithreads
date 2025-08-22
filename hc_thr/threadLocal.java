public class threadLocal {
    // 46.24

    // Create a ThreadLocal variable
    static ThreadLocal<Integer> threadLocalValue = ThreadLocal.withInitial(() -> 1); // default value = 1

    public static void main(String[] args) {

        // Thread 1
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1 initial value: " + threadLocalValue.get());
            threadLocalValue.set(threadLocalValue.get() + 1); // Increment by 1
            System.out.println("Thread 1 updated value: " + threadLocalValue.get());
        });

        // Thread 2
        Thread thread2 = new Thread(() -> {
            System.out.println("Thread 2 initial value: " + threadLocalValue.get());
            threadLocalValue.set(threadLocalValue.get() + 5); // Increment by 5
            System.out.println("Thread 2 updated value: " + threadLocalValue.get());
        });

        // Start threads
        thread1.start();
        thread2.start();

        // Main thread
        System.out.println("Main thread initial value: " + threadLocalValue.get());
        threadLocalValue.set(threadLocalValue.get() + 10); // Increment by 10
        System.out.println("Main thread updated value: " + threadLocalValue.get());
    }
}
