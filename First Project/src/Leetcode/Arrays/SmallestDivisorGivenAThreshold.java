package Leetcode.Arrays;

public class SmallestDivisorGivenAThreshold {
    public static void main(String[] args) {
        int[] arr = {44, 22, 33, 11, 1};
        int target = 5;
        int idx = 1;
        //Bekar Method
//        int mx = -1;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > mx) mx = arr[i];
//        }
//        for (int d=1;d<=mx;d++) {
//            int curr=0;
//            for (int i=0;i<arr.length;i++) {
//                if (arr[i]%d==0) curr+=arr[i]/d;
//                else curr=curr+arr[i]/idx + 1;
//            }
//            if (curr<=target) break;
//        }
//        System.out.println(d);

        //Method-2
        int mx = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > mx) mx = arr[i];
        }
        int low = 1, hi = mx;
        while (low <= hi) {
            int curr = 0;
            int mid = low + (hi - low) / 2;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % mid == 0) curr += arr[i] / mid;
                else curr += arr[i] / mid + 1;
            }
            if (curr <= target) {
                idx = mid;
                hi = mid - 1;
            } else low = mid + 1;
        }
        System.out.println(idx);
    }
}
