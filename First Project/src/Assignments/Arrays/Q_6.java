package Assignments.Arrays;

import java.util.Scanner;

public class Q_6 {
    public static void main(String[] args) {
        int[] arr={10,40,24,34,65,25};
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int count=0;
        for (int i=0;i<arr.length;i++) {
            if (arr[i]>x) count++;
        }
        System.out.println(">Elements greater than "+x+" are "+count);
    }
}
