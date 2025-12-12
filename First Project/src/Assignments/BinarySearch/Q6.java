package Assignments.BinarySearch;

import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        System.out.print(">Enter the number of coins: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=0;
        int low=0,hi=n;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            int sum=mid*(mid+1)/2;
            if (sum<n) {
                k=Math.max(k,mid);
                low=mid+1;
            } else hi=mid-1;
        }
        System.out.println(k);
    }
}
