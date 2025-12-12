package Assignments.MultidimensionalArrays;

import java.util.Scanner;

public class Q_3 {
    public static void main(String[] args) {
        int[][] arr={{1,2,-3,4},{0,0,-4,2},{1,-1,2,3},{-4,-5,-7,0}};
        System.out.print(">Enter the first coordinates : ");
        Scanner sc=new Scanner(System.in);
        int l1= sc.nextInt();
        int r1=sc.nextInt();
        System.out.print(">Enter the second coordinates : ");
        int l2=sc.nextInt();
        int r2=sc.nextInt();
        int sum=0;
        for (int i=l1;i<=l2;i++) {
            for (int j=r1;j<=r2;j++) {
                sum+=arr[i][j];
            }
        }
        System.out.println(sum);
    }
}
