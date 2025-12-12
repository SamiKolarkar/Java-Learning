package JavaPOE;

class A {
    static String s1="This is parent class A.";

    public A(String s) {
        System.out.println(s1);
        s1=s;
        System.out.println(s1);
    }

    public void printDescription() {
        System.out.println(s1);
    }
}

class B extends A {
    String s2;

    public B() {
        super("This is child class B.");
    }

    public void printDescription(String s2) {
        this.s2=s2;
        System.out.println(this.s2);
    }
}
public class DemonstrationOfthisAndsuperKeyword {
    public static void main(String[] args) {
        B b1=new B();
        b1.printDescription("This is the new description.");
    }
}
