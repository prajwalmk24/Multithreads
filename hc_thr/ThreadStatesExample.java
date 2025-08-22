public class ThreadStatesExample {

    public static void main(String[] args) {
        // New state: Thread is created but not started
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // Running state: The thread is actively running
                    System.out.println("Thread is running.");
                    Thread.sleep(2000); // Timed Waiting - sleeps for 2 seconds
                    System.out.println("Thread finished sleeping.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        System.out.println("State after creation (New): " + thread.getState());

        // Starting the thread - transitions to Runnable/Running state
        thread.start();
        System.out.println("State after start() call (Runnable or Running): " + thread.getState());

        try {
            // Give some time to ensure the thread goes into timed waiting (sleep)
            Thread.sleep(500);
            System.out.println("State during sleep (Timed Waiting): " + thread.getState());

            // Wait for the thread to complete (terminates after run method finishes)
            thread.join();
            System.out.println("State after thread completion (Terminated): " + thread.getState());

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
