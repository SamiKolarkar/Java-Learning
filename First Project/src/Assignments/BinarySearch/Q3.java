package Assignments.BinarySearch;

public class Q3 {
    public static void main(String[] args) {
        int[][] arr={{0,0,1,1},{1,1,1,1},{0,0,0,0}};
        int n=arr.length;
        int MaxOnes=0;
        int mx=0;
        for (int i=0;i<n;i++) {
            int m=arr[i].length;
            int low=0,hi=m-1;
            int currOnes=0;
            while (low<=hi) {
                int mid=low+(hi-low)/2;
                if (arr[i][mid]==1) {
                    currOnes += hi - mid + 1;
                    hi = mid - 1;
                } else low=mid+1;
            }
            if (MaxOnes<currOnes) {
                MaxOnes=currOnes;
                mx=i;
            }
        }
        System.out.println(mx);
    }
}
