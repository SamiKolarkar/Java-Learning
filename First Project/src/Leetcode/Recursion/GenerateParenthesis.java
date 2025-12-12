package Leetcode.Recursion;
import java.util.Scanner;

public class GenerateParenthesis {
    public static void PrintStrings(int n,String s,int o,int c) {
        if (s.length()==2*n) {
            System.out.println(s);
            return;
        }
        if (o<n) PrintStrings(n,s+"(",o+1,c);
        if (c<o) PrintStrings(n,s+")",o,c+1);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the length:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        PrintStrings(n,"(",1,0);
    }
}
