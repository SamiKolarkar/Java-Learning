package BasicSorting;

public class BubbleSort {
    public static void print(int[] arr){
        for (int ele:arr) {
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
//        int[] arr={5,1,3,1,2,6,4,7};
        int[] arr={3,1,2,5,4};
        int n=arr.length;
        print(arr);
//        // Bubble sort - 1
//        for (int x=0;x<n-1;x++) { // n-1 passes
//            for (int i=0;i<n-1;i++) {
//                if (arr[i]>arr[i+1]) {
//                    int temp=arr[i];
//                    arr[i]=arr[i+1];
//                    arr[i+1]=temp;
//                }
//            }
//        }
//        // Bubble sort - 2
//        for (int x=0;x<n-1;x++) { // n-1 passes
//            for (int i=0;i<n-1-x;i++) {
//                if (arr[i]>arr[i+1]) {
//                    int temp=arr[i];
//                    arr[i]=arr[i+1];
//                    arr[i+1]=temp;
//                }
//            }
//        }
//        // Bubble Sort - Optimised
        for (int x=0;x<n-1;x++) { // n-1 passes
            // check if after pass it is sorted or not
            boolean check = true; //true means sorted
            for (int i=0;i<n-1-x;i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    check=false; //false means unsorted
                }
            }
            if (check) break;
        }
        print(arr);
    }
}
