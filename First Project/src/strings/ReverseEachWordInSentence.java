package strings;

import java.util.Scanner;

public class ReverseEachWordInSentence {
    public static void partReverse(StringBuilder sb,int i,int j) {
        while (i<=j) {
            char temp=sb.charAt(i);
            sb.setCharAt(i,sb.charAt(j));
            sb.setCharAt(j,temp);
            i++;j--;
        }
    }
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        StringBuilder s=new StringBuilder(sc.nextLine());
        int i=0,j=0;
        while (j<s.length()) {
            if (s.charAt(j)!=' ') j++;
            else {
                partReverse(s,i,j-1);
                j++;i=j;
            }
        }
        partReverse(s,i,j-1);
        System.out.println(s);
    }
}