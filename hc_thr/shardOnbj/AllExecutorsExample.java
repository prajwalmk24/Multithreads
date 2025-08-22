package shardOnbj;

import java.util.concurrent.*;

public class AllExecutorsExample {

    public static void main(String[] args) {
        System.out.println("=== Fixed Thread Pool Example ===");
        fixedThreadPoolExample();

        System.out.println("\n=== Single Thread Executor Example ===");
        singleThreadExecutorExample();

        System.out.println("\n=== Scheduled Thread Pool Example ===");
        scheduledThreadPoolExample();
    }

    // 1. Fixed Thread Pool Example
    public static void fixedThreadPoolExample() {
        ExecutorService fixedPool = Executors.newFixedThreadPool(3); // 3 threads

        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            fixedPool.submit(() -> {
                System.out.println("FixedPool - Task " + taskId + " running on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000); // Simulate work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("FixedPool - Task " + taskId + " completed on " + Thread.currentThread().getName());
            });
        }

        fixedPool.shutdown();
        try {
            fixedPool.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // 2. Single Thread Executor Example
    public static void singleThreadExecutorExample() {
        ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor(); // 1 thread

        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            singleThreadExecutor.submit(() -> {
                System.out.println("SingleThread - Task " + taskId + " running on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // Simulate work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out
                        .println("SingleThread - Task " + taskId + " completed on " + Thread.currentThread().getName());
            });
        }

        singleThreadExecutor.shutdown();
        try {
            singleThreadExecutor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // 3. Scheduled Thread Pool Example
    public static void scheduledThreadPoolExample() {
        ScheduledExecutorService scheduledPool = Executors.newScheduledThreadPool(2); // 2 threads

        // Task to run after 3 seconds delay
        scheduledPool.schedule(() -> {
            System.out.println("Scheduled Task running on " + Thread.currentThread().getName());
        }, 3, TimeUnit.SECONDS);

        // Task to run repeatedly every 2 seconds after initial delay of 1 second
        scheduledPool.scheduleAtFixedRate(() -> {
            System.out.println("Repeating Task running on " + Thread.currentThread().getName());
        }, 1, 2, TimeUnit.SECONDS);

        // Let the main thread wait so scheduled tasks can execute
        try {
            Thread.sleep(8000); // Wait 8 seconds to observe output
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        scheduledPool.shutdown();
        try {
            scheduledPool.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
