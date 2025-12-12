package Recursion;

import java.util.Scanner;

public class CountGoodNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
//        int i=0;
//        while (i<n) {
//            if (i%2==0) count*=5;
//            else count*=4;
//            i++;
//        }
//        System.out.println(count);
        long odds=n/2,evens=(n-odds);
        System.out.println(((long)Math.pow(5,evens)%((int)Math.pow(10,9)+7))*((long)Math.pow(4,odds)%((int)Math.pow(10,9)+7)));
    }
}
