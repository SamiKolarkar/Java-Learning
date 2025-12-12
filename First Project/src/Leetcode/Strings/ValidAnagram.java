package Leetcode.Strings;

import java.util.Arrays;
import java.util.Scanner;

public class ValidAnagram {
    public static void main(String[] args) {
        System.out.print(">Enter the first string : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(">Enter the second string : ");
        String t=sc.nextLine();
        char[] news=s.toCharArray();
        Arrays.sort(news);
        char[] newt=t.toCharArray();
        Arrays.sort(newt);
        boolean bool=true;
        if (news.length!=newt.length) {
            bool=false;
            System.out.println(bool);
        } else {
            for (int i=0;i<news.length;i++) {
                if (news[i]!=newt[i]) {
                    bool=false;
                    System.out.println(bool);
                    break;
                }
            }
            if (bool) System.out.println(bool);
        }
    }
}
