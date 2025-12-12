package strings;

import java.util.Scanner;

public class ConvertIntegerToString {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=n+"";
        System.out.println(s);
    }
}
