package SortingRevision;

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr={5,4,3,9,8,7,6,2,1};
        for (int i=1;i<arr.length;i++) {
            for (int j=i;j>=1;j--) {
                if (arr[j]<arr[j-1]) {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
            }
        }
        for (int ele:arr) System.out.print(ele+" ");
    }
}
