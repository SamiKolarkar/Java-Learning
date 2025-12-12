package Leetcode.Recursion;

import java.util.Scanner;

public class GenerateBinaryStringsWithoutConsecutive1s {
    public static void PrintBinaryStrings(int n,String s) {
        if (n==s.length()) {
            System.out.println(s);
            return;
        }
        if (s.length()==0 || s.charAt(s.length()-1)=='0'){
            PrintBinaryStrings(n,s+0);
            PrintBinaryStrings(n,s+1);
        } else PrintBinaryStrings(n,s+0);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the length of string:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        PrintBinaryStrings(n,"");
    }
}
