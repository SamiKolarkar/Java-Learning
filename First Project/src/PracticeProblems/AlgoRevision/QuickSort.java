package PracticeProblems.AlgoRevision;

public class QuickSort {
    public static void swap(int[] arr,int i,int j) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static int Partition(int[] arr,int low,int high) {
        int index=low;
        int smaller=0;
        for (int i=low+1;i<=high;i++) {
            if (arr[low]>=arr[i]) smaller++;
        }
        index+=smaller;
        swap(arr,low,index);
        int i=low,j=high;
        while (i<index && j>index) {
            if (arr[j]>arr[index]) j--;
            else if (arr[i]<arr[index]) i++;
            else if (arr[i]>arr[index] && arr[index]>arr[j]) {
                swap(arr,i,j);
                i++;j--;
            }
        }
        return index;
    }
    public static void QuickSort(int[] arr,int low,int high) {
        if (low>=high) return;
        int pivot=Partition(arr,low,high);
        QuickSort(arr,low,pivot-1);
        QuickSort(arr,pivot+1,high);
    }
    public static void main(String[] args) {
        int[] arr={9,8,7,6,5,4,3,2,1};
        QuickSort(arr,0,arr.length-1);
        for (int num:arr) System.out.print(num+" ");
        System.out.println();
    }
}
