package Recursion;

import java.util.Scanner;

public class NthStair1or3Jumps {
    public static int NoOfWays(int n) {
        if (n<=1) return n;
        if (n<=3) return n-1;
        return NoOfWays(n-1)+NoOfWays(n-3);
    }
    public static void main(String[] args) {
        System.out.print(">Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(NoOfWays(n));
    }
}
