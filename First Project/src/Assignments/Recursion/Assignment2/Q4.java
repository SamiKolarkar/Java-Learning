package Assignments.Recursion.Assignment2;

public class Q4 {
    static void printSumTriangle(int[] arr) {
        if (arr.length<1) return;
        for (int ele:arr) System.out.print(ele+" ");
        System.out.println();
        int[] a=new int[arr.length-1];
        for (int i=1;i<arr.length;i++) a[i-1]=arr[i]+arr[i-1];
        printSumTriangle(a);
    }
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        printSumTriangle(arr);
    }
}
