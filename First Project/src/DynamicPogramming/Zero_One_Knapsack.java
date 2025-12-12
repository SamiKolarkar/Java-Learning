package DynamicPogramming;

import java.util.Arrays;

public class Zero_One_Knapsack {
    public static int maxProfit(int[] profits, int[] weights, int i, int maxW) {
        if (i==weights.length) return 0;
        int skip=maxProfit(profits,weights,i+1,maxW);
        if (weights[i]>maxW) return skip;
        int take=profits[i]+maxProfit(profits,weights,i+1,maxW-weights[i]);
        return Math.max(take,skip);
    }

    public static int maxProfitDP(int[] profits, int[] weights, int[][] dp, int i, int C) {
        if (i==profits.length) return 0;
        if (dp[i][C]!=-1) return dp[i][C];
        int skip=maxProfitDP(profits, weights, dp, i+1, C);
        if (weights[i]>C) return dp[i][C]=skip;
        int take=profits[i]+maxProfitDP(profits, weights, dp, i+1, C-weights[i]);
        return dp[i][C]=Math.max(take,skip);
    }

    public static void main(String[] args) {
        int[] profits = {5, 3, 9, 16};
        int[] weights = {1, 2, 8, 10};
        int maxW = 9;
        int[][] dp = new int[profits.length][maxW+1];
        for (int[] arr:dp) Arrays.fill(arr, -1);
        System.out.println(maxProfit(profits,weights,0,maxW));
        System.out.println(maxProfitDP(profits, weights, dp, 0, maxW));
    }
}