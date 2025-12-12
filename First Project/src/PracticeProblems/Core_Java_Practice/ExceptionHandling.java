package PracticeProblems.Core_Java_Practice;

import java.util.Scanner;

class DivideByZeroException extends Exception {
    public DivideByZeroException(String msg) {
        super(msg);
    }
}

public class ExceptionHandling {
    public static void main(String[] args) throws Exception {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print(">Enter the first number : ");
            int a=sc.nextInt();
            System.out.print(">Enter the second number : ");
            int b=sc.nextInt();
            if (b==0) throw new DivideByZeroException("Not divisible by zero");
            System.out.println(a/b);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.getStackTrace();
            ArithmeticException ae=new ArithmeticException();
            ae.initCause(e);
            throw ae;
        }
        System.out.println("Hey,program is successfully resumed.");
    }
}
