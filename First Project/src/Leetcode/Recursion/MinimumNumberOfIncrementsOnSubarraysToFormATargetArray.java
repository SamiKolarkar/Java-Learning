package Leetcode.Recursion;

public class MinimumNumberOfIncrementsOnSubarraysToFormATargetArray {
    // public static int generateInitial(int[] target,int[] initial) {
    //     int ans=0;
    //     int min=Integer.MAX_VALUE,minNums=target.length;
    //     while (minNums!=0) {
    //         minNums=0;
    //         for (int i=0;i<target.length;i++) {
    //             if (target[i]!=0 && min>=) {
    //                 min=target[i];
    //                 target[i]=0;
    //             }
    //         }
    //         for (int num:target) if (num>=min) minNums++;
    //         boolean start=false,end=false;
    //         for (int i=0;i<target.length;i++) {
    //             if (target[i]>=min && !end) {
    //                 start=true;
    //                 initial[i]++;
    //             } else {
    //                 if (start) {
    //                     start=false;
    //                     ans++;
    //                 }
    //                 end=true;
    //             }
    //         }
    //     }
    //     return ans;
    // }
    // public static void main(String[] args) {
    //     int[] target={1,2,3,2,1},initial=new int[target.length];
    //     System.out.println(generateInitial(target,initial));
    // }
}