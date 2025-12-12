package Leetcode.Arrays;

public class MiniMax2064 {
    public static boolean isPossible(int mid,int n,int[] arr) {
        int stores=0;
        for (int i=0;i<arr.length;i++) {
            if (arr[i]%mid==0) stores+=arr[i]/mid;
            else stores+=arr[i]/mid+1;
        }
        return stores<=n;
    }
    public static void main(String[] args) {
        int[] arr={15,10,10};
        int n=7;
        int m=arr.length;
        int low=1,hi=0;
        for (int i=0;i<m;i++) {
            hi=Math.max(hi,arr[i]);
        }
        int ans=0;
        while (low<=hi) {
            int mid = low + (hi - low) / 2;
            if (isPossible(mid, n, arr)) {
                ans = mid;
                hi = mid - 1;
            } else low = mid + 1;
        }
        System.out.println(ans);
    }
}
