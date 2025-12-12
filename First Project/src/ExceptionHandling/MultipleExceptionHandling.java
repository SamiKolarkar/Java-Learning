package ExceptionHandling;

public class MultipleExceptionHandling {
    public static void main(String[] args) {
        int a=8;
        int b=0;
        int values[]={12,45,8,6,2,9};
        int result=0;
        try {
            result=a/b;
            System.out.println(values[8]);
        } catch (ArithmeticException e) {
            System.out.println(">Cannot divide by zero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(">Index out of bounds.");
        }
        System.out.println(">Executed successfully.");
    }
}
