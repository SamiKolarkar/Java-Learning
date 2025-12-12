package PracticeProblems;

public class MergeSortPractice {
//    public static void merge(int[] a,int[] b,int[] result) {
//        int i=0,j=0,k=0;
//        while (i<a.length && j<b.length) {
//            if (a[i]<=b[j]) result[k++]=a[i++];
//            else result[k++]=b[j++];
//        }
//        while (i<a.length) result[k++]=a[i++];
//        while (j<b.length) result[k++]=b[j++];
//    }
//    public static void mergeSort(int[] arr) {
//        int n=arr.length;
//        if (n==1) return;
//        int[] a=new int[n/2];
//        int[] b=new int[n-n/2];
//        for (int i=0;i<n/2;i++) a[i]=arr[i];
//        for (int i=0;i<n-n/2;i++) b[i]=arr[i+n/2];
//        mergeSort(a);
//        mergeSort(b);
//        merge(a,b,arr);
//        a=null;b=null;
//    }

    public void quickSort(int[] arr) {

    }
    public static void main(String[] args) {
        int[] arr={45,22,94,85,12,53};
//        mergeSort(arr);
        for (int i=0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }
}
