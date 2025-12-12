package MultithreadingAndMutliprocessing;

//class MyThread extends Thread {
//    public void run() {
//        System.out.println(">Child Thread");
//    }
//}

class T11 extends Thread {
    public void run(){
        try {
            for (int i=0;i<10;i++) {
                System.out.println(i);
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class T22 extends Thread {
    public void run() {
        try {
            System.out.println(">This is thread 2.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class ThreadClassImplementation {
    public static void main(String[] args) throws Exception{
        System.out.println(">Main Thread");
//        MyThread t=new MyThread();
//        t.start();
        T11 t1=new T11();
        t1.start();
        T22 t2=new T22();
        t2.start();
    }
}
