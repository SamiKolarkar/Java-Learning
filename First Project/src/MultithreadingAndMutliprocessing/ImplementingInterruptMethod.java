package MultithreadingAndMutliprocessing;

class MyExThread extends Thread {
    public void run() {
        for (int i=0;i<5;i++) {
            try {
                System.out.println(">Thread Executing...");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(">Thread is Interrupted...");
            }
        }
    }
}
public class ImplementingInterruptMethod {
    public static void main(String[] args) {
        MyExThread t1=new MyExThread();
        t1.start();
        t1.interrupt();
    }
}
