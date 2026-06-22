public class SimpleNotifyExample {

    private final Object lock = new Object();
    private boolean isReady = false;

    //Thread1 - goes to sleep until is notified to awake
    public void waitForSignal(){
        synchronized (lock){;
            while(!isReady){

                try {
                    System.out.println("[Sleeper] Condition not met. Going to sleep....");
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();

                }
            }
            System.out.println("[Sleeper] Woke up ! Processing completed successfully");
        }
    }
//  Thread- 2
    public void sendSignal(){
        synchronized (lock){
            System.out.println("[Waker] Sending signal.....");
            isReady = true;

            System.out.println("[Waker] Calling notify() to wake up thread ");
            lock.notify();

            System.out.println("[Waker] Finish syncronized block. Realising lock");
        }
    }
    public static void main(String[] args) throws InterruptedException {
        SimpleNotifyExample example = new SimpleNotifyExample();




        }



    }
