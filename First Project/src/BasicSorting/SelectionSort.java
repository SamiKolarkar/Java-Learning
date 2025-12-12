package BasicSorting;

public class SelectionSort {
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
        // Selection Sort
        for (int i=0;i<n-1;i++) {
            int mn=Integer.MAX_VALUE,idx=-1;
            for (int j=i;j<n;j++) {
                if (mn>arr[j]) {
                    mn=arr[j];
                    idx=j;
                }
            }
            swap(arr,i,idx);
        }
        print(arr);
    }
}
