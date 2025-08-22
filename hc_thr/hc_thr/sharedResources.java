
package hc_thr;

class Voltile_Keyword {
        // 16.00
        private volatile boolean flag;

        public void setFlag(boolean value) {
                flag = value;
        }

        public boolean getFlag() {
                return flag;
        }

}

public class sharedResources {
        public static void main(String[] args) {
                Voltile_Keyword vk = new Voltile_Keyword();

                // Thread 1: Will wait until flag becomes true
                Thread thread1 = new Thread(() -> {
                        System.out.println("Thread 1: Waiting for flag to become true...");
                        while (!vk.getFlag()) {
                                // Busy-wait until flag is true
                                // Without volatile, this may become an infinite loop
                        }
                        System.out.println("Thread 1: Detected flag is true!");
                });

                // Thread 2: Will set the flag to true after 2 seconds
                Thread thread2 = new Thread(() -> {
                        try {
                                Thread.sleep(2000); // Sleep for 2 seconds
                        } catch (InterruptedException e) {
                                e.printStackTrace();
                        }
                        vk.setFlag(true);
                        System.out.println("Thread 2: Flag set to true!");
                });

                // Start both threads
                thread1.start();
                thread2.start();
        }
}

// before running this code, remove the volatile keyword and see the output.
// Thread 1: Waiting for flag to become true...
// Thread 2: Flag set to true!

// after running this code, add the volatile keyword and see the output.
// Thread 1: Waiting for flag to become true...
// Thread 2: Flag set to true!
// Thread 1: Detected flag is true!

// to solve visibility problem, we should use volatile keyword/ synchronized
// keyword

// to solve race condtion, we should use atomic keyword/synchronized keyword
