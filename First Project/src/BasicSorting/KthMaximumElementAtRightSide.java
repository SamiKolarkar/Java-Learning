package BasicSorting;

public class KthMaximumElementAtRightSide {
    public static void main(String[] args) {
        int[] arr={3,1,5,2,4};
        int n=arr.length;
        for (int i=n-1;i>=1;i--) {
            int mx=Integer.MIN_VALUE;
            int maxdx=-1;
            for (int j=i;j>=0;j--) {
                if (mx<arr[j]) {
                    maxdx=j;
                    mx=arr[j];
                }
            }
            int temp=arr[i];
            arr[i]=arr[maxdx];
            arr[maxdx]=temp;
        }
        for (int ele:arr) System.out.print(ele+" ");
    }
}
