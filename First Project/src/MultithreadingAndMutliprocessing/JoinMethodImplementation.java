package MultithreadingAndMutliprocessing;

class ThreadEx1 implements Runnable {
    public void run() {
        try {
            for (int i=0;i<5;i++) {
                System.out.println(">Executing ThreadEx1...");
                Thread.sleep(100);
            }
        } catch (Exception e) {
            System.out.println(">Error occurred.");
        }
    }
}

public class JoinMethodImplementation {
    public static void main(String[] args) throws Exception {
        System.out.println(">Main Thread Started!!!");
        ThreadEx1 e1=new ThreadEx1();
        Thread t1=new Thread(e1);
        t1.start();
//        t1.join();----->Waits untill t1 Thread completes it's job
        System.out.println(">Main Thread Ended!!!");
    }
}
