package MultithreadingAndMutliprocessing;

import java.util.Scanner;

class Thread1 extends Thread {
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

class Thread2 extends Thread {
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
public class CreatingMultipleThreads {
    public static void main(String[] args) {
        System.out.println(">Main Thread");
        Thread1 t1=new Thread1();
        t1.start();
        Thread t2=new Thread2();
        t2.start();
    }
}
