package PracticeProblems.WrapperClasses;

public class BoxingImplementation {
    public static void main(String[] args) {
        int a=10;
        Integer A=Integer.valueOf(a);
        System.out.println(A);
        int b=A.intValue();
        System.out.println(b);
    }
}
