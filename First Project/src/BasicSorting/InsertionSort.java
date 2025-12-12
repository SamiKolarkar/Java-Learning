package BasicSorting;

public class InsertionSort {
    public static void print(int[] arr){
        for (int ele:arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void swap(int[] arr,int i,int idx) {
        int temp=arr[i];
        arr[i]=arr[idx];
        arr[idx]=temp;
    }
    public static void main(String[] args) {
        int[] arr={1,435,-6,5,23};
        int n=arr.length;
        print(arr);
        // Insertion Sort
//        for (int i=1;i<n;i++) {
//            for (int j=i;j>=1 && arr[j]<arr[j-1];j--) {
//                swap(arr,j,j-1);
//            }
//        }
        for (int i=1;i<n;i++) {
            int j=i;
            while (j>=1 && arr[j]<arr[j-1]) {
                swap(arr,j,j-1);
                j--;
            }
        }
        print(arr);
    }
}
