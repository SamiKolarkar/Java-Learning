package SortingRevision;

public class CycleSort {
    public static void main(String[] args) {
        int[] arr={4,3,2,1,0};
        for (int i=0;i<arr.length;i++) {
            while (arr[i] != i ) {
                int temp=arr[i];
                arr[i]=arr[temp];
                arr[temp]=temp;
            }
        }
        for (int ele:arr) System.out.print(ele+" ");
    }
}
