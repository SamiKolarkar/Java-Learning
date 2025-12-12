package DynamicPogramming;

public class Memoization {
    public static int fibo(int n,int[] memo) {
        if (n<=1) return n;
        if (memo[n]!=0) return memo[n];
        memo[n]=fibo(n-1,memo)+fibo(n-2,memo);
        return memo[n];
    }
    public static void main(String[] args) {
        int n=6;
        int[] memo=new int[n+1]; // For storing all distinct function Calls
        System.out.println(fibo(n,memo));
    }
}
