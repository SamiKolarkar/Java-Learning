package Assignments.Arrays;

public class Q_15 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int target=6;
        int i=0,j=arr.length-1,k=i+1;
        boolean x=false;
        while (i<j) {
            while (k<j) {
                if (arr[i]+arr[j]+arr[k]==target) {
                    System.out.println(""+arr[i]+arr[j]+arr[k]);
                    x=true;break;
                } else if (arr[i]+arr[j]+arr[k]>target) {
                    if (arr[i]>arr[j]) i++;
                    else j--;
                } else if (arr[i]+arr[j]+arr[k]<target) {
                    if (arr[i]<arr[j]) i++;
                    else j--;
                }
            }
            if (x) break;
            k=i+1;
        }
    }
}
