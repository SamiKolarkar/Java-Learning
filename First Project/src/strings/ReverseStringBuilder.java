package strings;

import java.util.Scanner;

public class ReverseStringBuilder {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        StringBuilder s=new StringBuilder(sc.nextLine());
        int i=0,j=s.length()-1;
        while (i<j) {
            char temp=s.charAt(i);
            s.setCharAt(i,s.charAt(j));
            s.setCharAt(j,temp);
            i++;j--;
        }
        System.out.println(s);
    }
}
