package Leetcode.Arrays;

import java.util.ArrayList;
import java.util.Scanner;
public class TwoSum {
    public static void main(String[] args) {
        System.out.print(">Enter the size of array : ");
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.print(">Enter the elements : ");
        for (int i=0;i<size;i++) {
            arr[i]=sc.nextInt();
        }
        System.out.print(">Enter the target sum : ");
        int target=sc.nextInt();
        ArrayList<Integer> idx=new ArrayList<>();
        for (int i=0;i<arr.length;i++) {
            for (int j=i+1;j<arr.length;j++) {
                if (arr[i]+arr[j]==target) {
                    idx.add(i);
                    idx.add(j);
//                    break;
                }
            }
        }
        System.out.println(idx);
    }
}
