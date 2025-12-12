package SortingRevision;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr={5,4,3,9,8,7,6,2,1};
        for (int i=0;i<arr.length-1;i++) {
            int min=Integer.MAX_VALUE;
            int minIdx=-1;
            for (int j=i;j< arr.length;j++) {
                if (arr[j]<min) {
                    min=arr[j];
                    minIdx=j;
                }
            }
            if (minIdx!=-1) {
                int temp=arr[i];
                arr[i]=arr[minIdx];
                arr[minIdx]=temp;
            }
        }
        for (int ele:arr) System.out.print(ele+" ");
    }
}
