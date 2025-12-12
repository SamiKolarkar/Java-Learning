package ExceptionHandling;

class MyException extends Exception {
    public MyException(String msg) {
        super(msg);
    }
}

public class CustomException {
    public static void main(String[] args) {
        int num1=8;
        int num2=-2;
        try {
            if (num2<0) {
                throw new MyException("Negative number");
            } else {
                int result = num1 / num2;
                System.out.println(result);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
