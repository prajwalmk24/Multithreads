public class viirtualThreads {
    public static void main(String[] args) {
        int x = 1_00_000;

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < x; i++) {
                System.out.println("Thread 1: " + i);
            }
        });
    }
}
