class NumberTask implements Runnable {

    @Override
    public void run() {

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}

class LetterTask implements Runnable {

    @Override
    public void run() {

        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println(c);
        }
    }
}

public class Ex2 {

    public static void main(String[] args) {

        NumberTask numberTask = new NumberTask();
        LetterTask letterTask = new LetterTask();

        Thread t1 = new Thread(numberTask);
        Thread t2 = new Thread(letterTask);

        t1.start();
        t2.start();
    }
}