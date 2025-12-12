package Leetcode.Arrays;

import java.util.Arrays;

public class RotateArray {
    public static void main(String[] args) {
        int k=3;
        int[] arr={10,20,30,40,50,60,70};
        k=k%arr.length;
//        int[] nums=new int[arr.length];
//        int j=0;
//        for (int i=arr.length-k;i<arr.length;i++) {
//            nums[j]=arr[i];
//            j++;
//        }
//        for (int i=0;i<arr.length-k;i++) {
//            nums[j]=arr[i];
//            j++;
//        }
//        for (int i = 0; i < nums.length; i++) {
//            System.out.print(nums[i]+" ");
//        }
        swap(arr,0,k-1);
        swap(arr,0,k-1);
        swap(arr,k,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static   void swap(int[] arr,int i,int j){
        //TWO POINTER TECHNIQUE
        while (i<=j) {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;j--;
        }
    }
}
