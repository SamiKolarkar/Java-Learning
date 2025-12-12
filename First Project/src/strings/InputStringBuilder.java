package strings;

import java.util.Scanner;

public class InputStringBuilder {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
//        String s=sc.nextLine();-------->Or
        StringBuilder sb=new StringBuilder(sc.nextLine());
        System.out.println(sb);
        sb.setCharAt(1,'a');
        System.out.println(sb);
    }
}
