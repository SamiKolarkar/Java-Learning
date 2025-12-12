package PracticeProblems;

public class SortingPractice {
    public static void print(int[] arr) {
        for (int ele:arr) System.out.print(ele+" ");
    }
//    public static void merge(int[] a,int[] b,int[] c) {
//        int i=0,j=0,k=0;
//        while (i<a.length && j<b.length) {
//            if (a[i]<=b[j]) c[k++]=a[i++];
//            else c[k++]=b[j++];
//        }
//        while (i<a.length && k<c.length) c[k++]=a[i++];
//        while (j<b.length && k<c.length) c[k++]=b[j++];
//    }

//    public static void mergeSort(int[] arr,int lo,int hi) {
//        if (arr.length==1) return;
//        int[] a=new int[arr.length/2];
//        int[] b=new int[arr.length-arr.length/2];
//        for (int i=0;i<arr.length/2;i++) a[i]=arr[i];
//        for (int i=0;i<arr.length-arr.length/2;i++) b[i]=arr[i+arr.length/2];
//        mergeSort(a,0,arr.length/2-1);
//        mergeSort(b,arr.length/2, arr.length-1);
//        merge(a,b,arr);
//    }
    public static void main(String[] args) {
        int[] arr={10,26,73,7,97,3,27};
        print(arr);
        int n=arr.length;
        // Bubble Sort
//        for (int i=0;i<n-1;i++) {
//            boolean flag = true;
//            for (int j = 0; j < n - 1 - i; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                    flag = false;
//                }
//            }
//            if (flag) break;
//        }

        // Selection Sort
//        for (int i=0;i<n-1;i++) {
//            int min=Integer.MAX_VALUE;
//            int minidx=-1;
//            for (int j=i;j<n;j++) {
//                if (arr[j]<min) {
//                    min=arr[j];
//                    minidx=j;
//                }
//            }
//            int temp=arr[i];
//            arr[i]=arr[minidx];
//            arr[minidx]=temp;
//        }

        // Insertion Sort
//        for (int i=1;i<n;i++) {
//            for (int j=i;j>=1;j--) {
//                if (arr[j]<arr[j-1]) {
//                    int temp=arr[j];
//                    arr[j]=arr[j-1];
//                    arr[j-1]=temp;
//                }
//            }
//        }

        // Merge Sort
//        mergeSort(arr,0,n-1);
        System.out.println();
        print(arr);
    }
}
