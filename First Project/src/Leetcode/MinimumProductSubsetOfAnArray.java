package Leetcode;

public class MinimumProductSubsetOfAnArray {
    public static void main(String[] args) {
        int[] nums={-1,-2,-3,0};
        if (nums.length==0) System.out.println(0);
        int negaMax=Integer.MIN_VALUE,posiMin=Integer.MAX_VALUE;
        int countNeg=0,countZero=0;
        int product=1;
        for (int i=0;i<nums.length;i++) {
            if (nums[i]==0) {
                countZero++;
                continue;
            }
            else if (nums[i]<0) {
                countNeg++;
                negaMax = Math.max(negaMax, nums[i]);
            } else posiMin=Math.min(posiMin,nums[i]);
            product*=nums[i];
        }
        if (countZero==nums.length || (countNeg==0 && countZero>0)) System.out.println(0);
        if (countNeg==0) System.out.println(posiMin);
        if (countNeg%2==0 && countNeg!=0) System.out.println(product/negaMax);
        else System.out.println(product);
    }
}
