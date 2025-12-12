package Leetcode.Arrays;

public class Sqrt {
    public static void main(String[] args) {
        int num=2147395599;
        long ans=0;
        long low=0,hi=(long)num;
        while (low<=hi) {
            long mid=low+(hi-low)/2;
            if (mid*mid==num) {
                ans=(int)mid;
                break;
            } else if (mid*mid<num) low=mid+1;
            else if (mid*mid>num) hi=mid-1;
        }
        if (ans==0) ans=hi;
        System.out.println(ans);
    }
}
