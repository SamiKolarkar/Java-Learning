package DynamicPogramming;

import java.util.Arrays;

public class FriendsPairingProblem {

    ///  PROBLEM :- I am calculating for  all (n-1) possible paris but it can be done directly so no need
//    static long count=0;
//    public static void findPairs(int n) {
//        if (n<=0) {
//            count++;
//            return;
//        }
//        for (int i=1;i<=n-1;i++) findPairs(n-2);
//        findPairs(n-1);
//    }

    /// Normal Approach
    public static long findPairs(int n) {
        if (n<=2) return n;
        return (n-1)*findPairs(n-2)+findPairs(n-1); /// (n-1) denotes there will be (n-1) possible pairs in them
        ///  there will be more pairing since the work is not done yet we multiply and then add for only single
        ///  remaining elements
    }

    /// DP Approach
    public static long findPairs(int n,long[] dp) {
        if(n<=2) return dp[n]=n;
        if (dp[n]!=-1) return dp[n];
        return dp[n]=(n-1)*findPairs(n-2)+findPairs(n-1);
    }

    public static long countFriendsPairings(int n) {
        long[] dp=new long[n+1];
        Arrays.fill(dp,-1);
        return findPairs(n,dp);
        //return findPairs(n);
        //return count;
    }
    public static void main(String[] args) {
        System.out.println(countFriendsPairings(18));
    }
}
