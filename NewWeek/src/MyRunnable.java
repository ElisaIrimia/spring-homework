public class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public static void main(String[] args) {
        Thread r = new Thread(new MyRunnable(), "Worker-1");
        Thread r2 = new Thread(new MyRunnable(), "Worker-2");
        r.start();
        r2.start();
    }
}
