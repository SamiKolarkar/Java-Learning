package PracticeProblems.Core_Java_Practice;

class MyException extends Exception {
    public MyException(String msg) {
        super(msg);
    }
}

public class ExceptionHandlingPractice {
    public static void main(String[] args) throws Exception{
//        try {
//            int a=2;
//            int result = a/0; // ------>Compile time exception , checked at runtime
//        } catch (Exception e) {
//            System.out.println(">Invalid Operation "+e);
//        }
//        BufferedReader br=null;
//        br=new BufferedReader(new InputStreamReader(System.in)); // ------->Unchecked exception , checked at the compile time

//        try { // ---------> Creating Custom Exception
//            int n=-1;
//            if (n<0) throw new MyException("Negative Number!!!");
//            else System.out.println(">The given number is positive.");
//        } catch (Exception e) {
//            System.out.println(e);
//        }

//        int a; ------------>InputMismatchException
//        Scanner sc=new Scanner(System.in);
//        try {
//            a=sc.nextInt();
//        } catch (InputMismatchException e) {
//            System.out.println(">Wrong Input Type!!!");
//        } finally {
//            System.out.println(">To close resource always.");
//        }

//        int num=0; ------>Try With Resource
//        // try with resources
//        // The resource are created when try block is executed
//        // && the resources are closed as soon as try block is finished executing
//        // Our main intention was to utilize the resource and close it
//        try (Scanner sc=new Scanner(System.in)) {
//            System.out.print(">Enter the number : ");
//            num=sc.nextInt();
//        } catch (InputMismatchException e) {
//            System.out.println(">Wrong input type...");
//        }

//        try {      -------->The user friendly message from compiler for error
//            int a=8/0;
//            System.out.println(a);
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
    }
}