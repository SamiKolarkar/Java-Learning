package JavaPOE;

class MyThread1 extends Thread {
    public void run() {
        try {
            for (int i=0;i<=20;i+=2) {
                System.out.println(i);
                Thread.sleep(10);
            }
        } catch (Exception e) {
            System.out.println(">Invalid Operation.");
        }
    }
}

class MyThread2 extends Thread {
    public void run() {
        try {
            for (int i=1;i<20;i+=2) {
                System.out.println(i);
                Thread.sleep(10);
            }
        } catch (Exception e) {
            System.out.println(">Invalid Operation.");
        }
    }
}
public class EvenOddPrintingUsingTwoThread {
    public static void main(String[] args) {
        MyThread1 t1=new MyThread1();
        MyThread2 t2=new MyThread2();
        t1.start();
        t2.start();
    }
}
