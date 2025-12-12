package MultithreadingAndMutliprocessing;

class MyCar implements Runnable {
    //synchronized
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName()+" Has entered the parking lot.");
            Thread.sleep(1000);
            synchronized(this) {
                System.out.println(Thread.currentThread().getName() + " Got into car to drive.");
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName() + " Started to drive the car.");
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getName() + " Came back and parked the car.");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println(">Error occurred.");
        }
    }
}
public class SynchronizedKeyword {
    public static void main(String[] args) {
        MyCar c=new MyCar();
        Thread t1=new Thread(c);
        Thread t2=new Thread(c);
        Thread t3=new Thread(c);
        t1.setName(">SON-1");
        t2.setName(">SON-2");
        t3.setName(">SON-3");
        t1.start();
        t2.start();
        t3.start();
    }
}
