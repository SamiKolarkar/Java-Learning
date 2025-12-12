package GreedyTechnique.Assignment;

public class MinimumNoOfOperationsToMakeArrayZero {
    public static int min(int arr[]) {
        int min=Integer.MAX_VALUE;
        for (int ele:arr) if (ele!=0 && min>ele) min=ele;
        return min;
    }
    public static void main(String[] args) {
        int[] arr={1,5,0,3,5};
        int count=0;
        int x=min(arr);
        while (x!=Integer.MAX_VALUE) {
            count++;
            for (int i=0;i<arr.length;i++) if (arr[i]!=0) arr[i]-=x;
            x=min(arr);
        }
        System.out.println(count);
    }
}
