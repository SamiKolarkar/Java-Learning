package strings;

import java.util.Scanner;

public class PrintSubstringsOfAString {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        for (int i=0;i<s.length();i++) {
            for (int j=i+1;j<=s.length();j++) {
                System.out.print(s.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}
