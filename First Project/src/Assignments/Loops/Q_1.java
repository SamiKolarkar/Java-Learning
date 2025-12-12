package Assignments.Loops;

import java.util.Scanner;

public class Q_1 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for (int i=1;i<=n;i++) {
            sum+=i;
        }
        System.out.println(">The sum is : "+sum);
    }
}
