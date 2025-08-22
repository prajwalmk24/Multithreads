package threadpool;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class threadpool {
    public static void main(String[] args) {

        // Core pool size: 2, Max pool size: 4, Keep-alive time: 10 sec, Queue capacity:
        // 2
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2, // corePoolSize
                4, // maximumPoolSize
                10, // keepAliveTime
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2) // Task queue capacity
        );

        // Submitting 6 tasks to test queue and pool behavior
        for (int i = 1; i <= 6; i++) {
            int taskId = i;
            executor.execute(() -> {
                System.out.println("Task " + taskId + " is running on thread " + Thread.currentThread().getName());
                try {
                    Thread.sleep(3000); // Simulating work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Task " + taskId + " is completed on thread " + Thread.currentThread().getName());
            });
        }

        // Shut down executor after submitting tasks
        executor.shutdown();
        try {
            // Wait for all tasks to finish
            executor.awaitTermination(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All tasks completed.");
    }
}
