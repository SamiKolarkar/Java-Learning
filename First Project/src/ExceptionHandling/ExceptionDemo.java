package ExceptionHandling;

public class ExceptionDemo {
    public static void main(String[] args) {
        int a=6;
        int b=0;
        int result=0;
        try {
            result=a/b;
        } catch (ArithmeticException e){
            System.out.println(e);
            System.out.println(">Something went wrong");
        }
        System.out.println(result);
        System.out.println(">Executed Successfully...");
    }
}
