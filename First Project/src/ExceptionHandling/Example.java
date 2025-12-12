package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        int num=0;
        System.out.print(">Enter a number : ");
        Scanner sc=new Scanner(System.in);
        try {
            num=sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println(">Wrong input type...");
        } finally { //Used to close resources at any cost...
            sc.close();
            System.out.println(">Resource close");
        }
        System.out.println(num);
    }
}
