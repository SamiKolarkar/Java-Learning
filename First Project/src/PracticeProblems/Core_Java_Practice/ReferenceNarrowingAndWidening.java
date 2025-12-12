package PracticeProblems.Core_Java_Practice;

class A {
    int a;
}

class B extends A {
    int b;
}

public class ReferenceNarrowingAndWidening {
    public static void main(String[] args) {
        A a1=new A();
        B b1=new B();
        A b2=new B();
        B a2=(B)b2;
        System.out.println(">Reference type related narrowing : "+a2);
        // B a2=(B)new A();  ---->  NOT POSSIBLE
        // System.out.println(">Reference type related narrowing : "+a2.hashCode());
        System.out.println(">Reference type related widening : "+b2);
    }
}
