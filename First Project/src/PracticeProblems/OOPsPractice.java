package PracticeProblems;//class Calculator {
//    public void add(int a,int b) {
//        int result=a+b;
//        System.out.println(">The result of the addition is :"+result);
//    }
//}

class Demo {
    public static int a=9;
    public static int b;
    public int c;
    public int d=2;

    public static int getB() {
        return b;
    }

    public static int getA() {
        return a;
    }

    public int getC() {
        return c;
    }

    public int getD() {
        return d;
    }
}
public class OOPsPractice {
    public static void main(String[] args) {
        Demo d1=new Demo();
        System.out.println(d1.getC());
        System.out.println(d1.getD());
        d1.c=10;
        d1.d=11;
        System.out.println(d1.c);
        System.out.println(d1.getD());
        Demo.a=15;
        Demo.b=16;
        System.out.println(d1.getA());
        System.out.println(d1.getB());
        Demo d2=new Demo();
        System.out.println(d2.getC());
        System.out.println(d2.getD());
        System.out.println(d1.getA());
        System.out.println(d1.getB());
    }
//    public static void main(String[] args) {
//        Calculator c1=new Calculator();
//        c1.add(10,20);
//    }
}
