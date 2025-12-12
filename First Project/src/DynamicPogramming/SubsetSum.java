package DynamicPogramming;

import java.util.Arrays;

public class SubsetSum {
    public static boolean findSubset(int[] arr, int target, int i) {
        if (i==arr.length) {
            if (target==0) return true;
            else return false;
        }
        boolean skip=findSubset(arr,target,i+1);
        if (target-arr[i]>target) return false; //Valid for only +ve numbers
        boolean take=findSubset(arr,target-arr[i],i+1);
        return skip || take;
    }

    public static boolean findSubset(int[] arr, int[][] dp, int target, int i) {
        if (i==arr.length) return (target==0);
        if (dp[i][target]!=-1) return (dp[i][target]==1);
        boolean skip=findSubset(arr,dp,target,i+1);
        if (target-arr[i]<0) {
            dp[i][target]=(skip)?1:0;
            return skip;
        }
        boolean take=findSubset(arr,dp,target-arr[i],i+1);
        dp[i][target]=(skip || take)?1:0;
        return skip || take;
    }

    public static void main(String[] args) {
        int[] arr={8,5,2,4};
        int target=16;
        System.out.println(findSubset(arr,target,0));
        int[][] dp=new int[arr.length][target+1];
        for (int[] temp:dp) {
            Arrays.fill(temp,-1);
        }
        System.out.println(findSubset(arr,dp,target,0));
    }
}
