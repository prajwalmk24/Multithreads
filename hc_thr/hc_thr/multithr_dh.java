
package hc_thr;

public class multithr_dh {

    // jmm how data is handled in multi threaded model
    // to understand shared object in threads I have created common object
    public static Object object = new Object();

    public static void main(String[] args) {

        // 3
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.err.println("runnable object");
                System.out.println("getName   -> " + Thread.currentThread().getName());
                System.out.println("getState  -> " + Thread.currentThread().getState());
                System.out.println("Shared Object1 " + object.hashCode());

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread objthread1 = new Thread(runnable, "xoxo thread");

        // here everything is getting executed until thread waits for 2 secs.
        // we need to set demon to true so that it doen't wait for 2 secs

        // objthread1.setDaemon(true);
        objthread1.start(); // it will print Implementing the Runnable interface and assgining to thread3
        System.out.println("Main thread ended ");

        Runnable runnable2 = new Runnable() {
            @Override
            public void run() {
                System.err.println("runnable object");
                System.out.println("getName   -> " + Thread.currentThread().getName());
                System.out.println("getState  -> " + Thread.currentThread().getState());
                System.out.println("Shared Object2 " + object.hashCode());

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread objthread12 = new Thread(runnable2, "xoxo thread");

        // here everything is getting executed until thread waits for 2 secs.
        // we need to set demon to true so that it doen't wait for 2 secs

        // objthread12.setDaemon(true);
        objthread12.start();
    }
}
