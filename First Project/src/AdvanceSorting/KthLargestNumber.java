package AdvanceSorting;

public class KthLargestNumber {
    public static void swap(int[] arr,int i,int j) {
    int temp=arr[i];
    arr[i]=arr[j];
    arr[j]=temp;
}
    public static int partition(int[] arr,int lo,int hi) {
        int pivot=arr[lo] , pidx=lo;
        int smallerCount=0;
        for (int i=lo+1;i<=hi;i++) {
            if (arr[i]<=pivot) smallerCount++;
        }
        int correctIdx=pidx+smallerCount;
        swap(arr,pidx,correctIdx);
        // partition
        int i=lo,j=hi;
        while (i<correctIdx && j>correctIdx) {
            if (arr[i]<pivot) i++;
            else if (arr[j]>pivot) j--;
            else if (arr[i]>pivot && arr[j]<pivot) swap(arr,i,j);
        }
        return correctIdx;
    }
    public static void quickSelect(int[] arr,int lo,int hi,int k) {
        if (lo>=hi) return;
        //pivot (arr[low]) ko sahi jagah rakho
        // & left part mein <=pivot
        int idx=partition(arr,lo,hi);
        if (idx==k-1) {
            System.out.println(arr[idx]);
            return;
        }
        if (idx<k-1) quickSelect(arr,idx+1,hi,k);
        else quickSelect(arr,lo,idx-1,k);
    }
    public static void main(String[] args) {
        int[] arr={2,4,6,1,64,8,42,0};
        quickSelect(arr,0,arr.length-1, arr.length-1+1);
    }
}
