package JavaPOE;

class MyThread3 extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getPriority());
    }
}

public class SetThreadPriorityAndDisplayNames {
    public static void main(String[] args) throws Exception{
        MyThread3 t1=new MyThread3();
        MyThread3 t2=new MyThread3();
        t1.start();
        t1.setName(">Thread 1.");
        t1.setPriority(5);
        t2.start();
        t2.setName(">Thread 2.");
        t2.setPriority(1);
    }
}
