class MyThread extends Thread {
private int  num;
public MyThread(int num) {
this.num = num;
}

    @Override
    public void run() {
        for(int i=0; i<5; i++){
            System.out.println(Thread.currentThread().getName() + "processing item :" + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class Threads {
    public static void main(String[] args) {

       // Thread thread = new MyThread();
        //Thread thread2 = new MyThread();
       // thread.start();
       // thread2.start();
        for(int i=0; i<5; i++){
            new MyThread(i).start();

        }
    }
}
