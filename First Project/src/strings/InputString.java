package strings;

import java.util.Scanner;

public class InputString {
    public static void main(String[] args) {
        System.out.print(">Enter the sentence : ");
        Scanner sc=new Scanner(System.in);
        String c=sc.nextLine();
        System.out.print(">Hi ");
        System.out.println(c);
        for (int i=0;i<c.length();i++) {
            for (int j=i;j<c.length();j++) {
                System.out.println(c.substring(i,j+1));
            }
        }
    }
}
