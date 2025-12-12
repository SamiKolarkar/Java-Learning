package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryWithResource {
    public static void main(String[] args) {
        int num=0;
        // try with resources
        // The resource are created when try block is executed
        // && the resources are closed as soon as try block is finished executing
        // Our main intention was to utilize the resource and close it
        try (Scanner sc=new Scanner(System.in)) {
            System.out.print(">Enter the number : ");
            num=sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(">Wrong input type...");
        }
    }
}
