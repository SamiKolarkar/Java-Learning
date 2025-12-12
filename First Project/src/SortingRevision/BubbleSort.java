package SortingRevision;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={9,8,7,6,5,4,3,2,1};
        for (int i=0;i<arr.length-1;i++) {
            boolean check=true;
            for (int j=0;j<arr.length-1-i;j++) {
                if (arr[j]>arr[j+1]) {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    check=false;
                }
            }
            if (check) break;
        }
        for (int ele:arr) System.out.print(ele+" ");
    }
}
