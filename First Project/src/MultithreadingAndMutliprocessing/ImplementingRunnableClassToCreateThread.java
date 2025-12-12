package MultithreadingAndMutliprocessing;

import java.util.Scanner;

class T1 implements Runnable {
    public void run() {
        System.out.println(">Calculation task.");
        Scanner sc=new Scanner(System.in);
        System.out.print(">Enter the first number : ");
        int a=sc.nextInt();
        System.out.print(">Enter the second number : ");
        int b=sc.nextInt();
        int result=a+b;
        System.out.println(">The result of addition is : "+result);
        result=a-b;
        System.out.println(">The result of subtraction is : "+result);
        System.out.println(">Calculation end.");
    }
}

class T2 implements Runnable {
    public void run() {
        try {
            System.out.println(">Displaying numbers.");
            for (int i=0;i<3;i++) {
                System.out.println(i);
                Thread.sleep(2000);
            }
            System.out.println(">Displayed the numbers.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class ImplementingRunnableClassToCreateThread {
    public static void main(String[] args) {
        System.out.println(">Main Thread");
        T1 t1=new T1();
        T2 t2=new T2();
        Thread th1=new Thread(t1);
        Thread th2=new Thread(t2);
        th1.start();
        th2.start();
    }
}
