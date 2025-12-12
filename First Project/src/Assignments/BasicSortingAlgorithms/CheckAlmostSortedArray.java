package Assignments.BasicSortingAlgorithms;

import java.util.Arrays;

public class CheckAlmostSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        // Method-1
//        int[] nums = Arrays.copyOf(arr, arr.length);
//        Arrays.sort(nums);
//        boolean check=true;
//        for (int i=0;i<nums.length;i++) {
//            for (int j=0;j<arr.length;j++) {
//                if (nums[i]==arr[j]) {
//                    if (i-j>1) check=false;
//                    else if (i-j<-1) check = false;
//                }
//            }
//        }
//        System.out.println(check);

        // Method-2
        int n=arr.length;
        for (int i=0;i<n-1;i++) {
            if (arr[i]>arr[i+1]) {
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }
        }
        boolean check=true;
        for (int i=0;i<n-1;i++) {
            if (arr[i]>arr[i+1]) check=false;
        }
        if (check) System.out.println(true);
        else System.out.println(false);
    }
}