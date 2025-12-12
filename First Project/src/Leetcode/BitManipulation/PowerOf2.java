package Leetcode.BitManipulation;

public class PowerOf2 {
    public static void main(String[] args) {
        int n=32;
        System.out.println((n & (n>>1)) == 0);
    }
}
