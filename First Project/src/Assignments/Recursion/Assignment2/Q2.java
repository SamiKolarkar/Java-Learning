package Assignments.Recursion.Assignment2;

public class Q2 {
    public static void print(int[] arr,int i,int ele) {
        if (i==arr.length) {
            System.out.println(-1);
            return;
        }
        if (arr[i]==ele) {
            System.out.println(i);
            return;
        }
        print(arr,i+1,ele);
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int ele=4;
        print(arr,0,ele);
    }
}
