package Leetcode.Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {
        List<List<Integer>> arr = new ArrayList<>();
        System.out.print(">Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i=0;i<n;i++) {
            ArrayList<Integer> temp=new ArrayList<>(i+1);
            for (int j=0;j<=i;j++) {
                if (j==0 || j==i) temp.add(1);
                else temp.add(arr.get(i-1).get(j)+arr.get(i-1).get(j-1));
            }
            arr.add(temp);
        }
        System.out.println(arr);
    }
}
