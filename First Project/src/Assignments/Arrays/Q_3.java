package Assignments.Arrays;

public class Q_3 {
    public static void main(String[] args) {
        int[] arr={10,50,20,60,40};
        int mn=Integer.MAX_VALUE;
        for (int i=0;i<arr.length;i++) {
            mn=Math.min(mn,arr[i]);
        }
        System.out.println(mn);
    }
}
