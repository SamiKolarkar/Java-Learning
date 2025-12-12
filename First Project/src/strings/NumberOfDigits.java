package strings;

import java.util.Scanner;

public class NumberOfDigits {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=Integer.toString(n);
//        String s=""+n;
        System.out.println(">There are "+s.length()+" digits");
    }
}
