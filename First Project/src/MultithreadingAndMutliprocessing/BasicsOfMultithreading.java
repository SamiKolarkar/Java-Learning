package MultithreadingAndMutliprocessing;

public class BasicsOfMultithreading {
    public static void main(String[] args) {
        System.out.println(">Main Thread.");
        System.out.println(">Before Changing : ");
        String name=Thread.currentThread().getName();
        System.out.println(">The name of the thread is : "+name);
        System.out.println(">The priority of main thread is : "+Thread.currentThread().getPriority());

        System.out.println(">After Changing : ");
        Thread t=Thread.currentThread();
        t.setName("PW");
        t.setPriority(1);

        name=Thread.currentThread().getName();
        System.out.println(">Now the name of the thread is : "+name);
        System.out.println(">It's priority is : "+Thread.currentThread().getPriority());
    }
}
