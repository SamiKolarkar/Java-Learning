package Leetcode.Arrays;

public class SortColors {
    public static void main(String[] args) {
        int[] arr={0,1,2,0,1,2,1,2,0,0};
        // Method I
//        int z=0,o=0,t=0;
//        for (int i=0;i<arr.length;i++) {
//            if (arr[i] == 0) z++;
//            else if (arr[i]==1) o++;
//            else if (arr[i]==2) t++;
//        }
//        for (int i=0;i<arr.length;i++) {
//            if (i<z) arr[i]=0;
//            else if (i<z+o) arr[i]=1;
//            else arr[i]=2;
//        }
        // Method II (DUTCH FLAG ALGORITHM)
        int low=0;
        int mid=0;
        int hi=arr.length-1;
        while (mid<hi) {
            if (arr[mid]==0) {
                swap(arr,mid,low);
                mid++;low++;
            }
            else if (arr[mid]==1) {
                mid++;
            }
            else if (arr[mid]==2) {
                swap(arr,mid,hi);
                hi--;
            }
        }
        for (int i=0;i<arr.length;i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void swap(int[] arr,int i,int j) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
