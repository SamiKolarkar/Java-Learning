package Assignments.Arrays;

public class Q_8 {
    public static void main(String[] args) {
        int[] arr={10,40,50,60};
        boolean sorted=true;
        for (int i=1;i<arr.length;i++) {
            if (arr[i-1]>arr[i]) {
                sorted=false;
                break;
            }
        }
        if (sorted) System.out.println(">The given array is sorted.");
        else System.out.println(">The given array is not sorted.");
    }
}
