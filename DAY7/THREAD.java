package DAY7;

class MyThread extends Thread {
    public void run() {
        for(int i = 1 ; i <= 5; i++) {
            System.out.println("Threads : " + i);
        }
    }
}
class MyTask implements Runnable {
    public void run() {
        for(int i = 1 ; i <= 5; i++) {
            System.out.println("Runnable : " + i);
        }
    }
}

public class THREAD {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();

        MyTask r2 = new MyTask();
        Thread t2 = new Thread(r2);
        t2.start();
    }  
}
