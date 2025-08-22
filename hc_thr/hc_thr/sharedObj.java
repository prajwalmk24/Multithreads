package hc_thr;

public class sharedObj extends Thread {

    public void run() {
        System.err.println("run mthod");
    }

    public static void main(String[] args) {

        System.err.println("Main Method ");

        Thread thread = new Thread(); // nothing will be printed
        thread.start();

        // 1
        sharedObj createth = new sharedObj();
        createth.start(); // it will print run method

        // 2
        Thread thread2 = new Thread(() -> {
            System.err.println("thread2 object");

        });
        thread2.start(); // it will print thread2 object

        // 3
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.err.println("runnable object");
                System.out.println("getName   -> " + Thread.currentThread().getName());
                System.out.println("getState  -> " + Thread.currentThread().getState());

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread thread3 = new Thread(runnable, "xoxo thread");

        // here everything is getting executed until thread waits for 2 secs.
        // we need to set demon to true so that it doen't wait for 2 secs

        thread3.setDaemon(true);
        thread3.start(); // it will print Implementing the Runnable interface and assgining to thread3
        System.out.println("Main thread ended ");

    }
}
