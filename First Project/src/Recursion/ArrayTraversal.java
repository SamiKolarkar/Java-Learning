package Recursion;

public class ArrayTraversal {
    public static void print(int[] arr,int i) {
        if (i==arr.length) return;
        System.out.print(arr[i]+" ");
        print(arr,i+1);

    }
    public static void main(String[] args) {
        int[] arr={1,3,5,7,2,8,3,9};
        print(arr,0);
    }
}
