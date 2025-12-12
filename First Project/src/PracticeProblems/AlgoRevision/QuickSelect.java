package PracticeProblems.AlgoRevision;

public class QuickSelect {
    public static void swap(int[] arr,int i,int j) {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static int Partition(int[] arr,int low,int high) {
        int pindex=low;
        int smallerCount=0;
        for (int i=low+1;i<=high;i++) if (arr[pindex]>=arr[i]) smallerCount++;
        pindex+=smallerCount;
        swap(arr,low,pindex);
        int i=low,j=high;
        while (i<pindex && j>pindex) {
            if (arr[pindex]>arr[i]) i++;
            else if (arr[pindex]<arr[j]) j--;
            else if (arr[pindex]<arr[i] && arr[pindex]>arr[j]) {
                swap(arr,i,j);
                i++;j--;
            }
        }
        return pindex;
    }
    public static int QuickSelect(int[] arr,int k,int low,int high) {
        if (low>high) return -1;
        int pivot=Partition(arr,low,high);
        System.out.println(pivot);
        if (pivot>k) return QuickSelect(arr,k,low,pivot-1);
        else if (pivot<k) return QuickSelect(arr, k, pivot+1,high);
        else return arr[pivot];
    }
    public static void main(String[] args) {
        int[] arr={9,8,7,6,5,42,1};
        int k=4;
        System.out.println(QuickSelect(arr,k-1,0,arr.length-1));
    }
}
