package Assignments.BasicSortingAlgorithms;

public class ReturnKthSmallestElement {
    public static void main(String[] args) {
        int[] arr={15,2,7,3,6,8,4};
        int k=4;
        int n=arr.length;
        for (int i=1;i<=n-1;i++) {
            for (int j=i;j>=1;j--) {
                if (arr[j-1]>arr[j]) {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
            }
        }
        for (int ele:arr) System.out.print(ele+" ");
        System.out.println(arr[k-1]);
    }
}
