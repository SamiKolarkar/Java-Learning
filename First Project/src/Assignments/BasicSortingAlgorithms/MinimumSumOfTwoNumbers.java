package Assignments.BasicSortingAlgorithms;

import java.util.Arrays;

public class MinimumSumOfTwoNumbers {
    public static void main(String[] args) {
        int[] arr={0,1,3,2,7,8,6,4,9,5};
        int[] arr1=Arrays.copyOf(arr,arr.length);
        int[] arr2= Arrays.copyOf(arr,arr.length);
        int num=0;
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for (int i=0;i<arr.length;i++) {
            num=num*10+(arr1[i]+arr2[i]);
        }
        System.out.println(num);
    }
}
