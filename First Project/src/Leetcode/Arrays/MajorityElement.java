package Leetcode.Arrays;

import java.util.Arrays;

public class MajorityElement {
    public static void main(String[] args) {
        int[] arr={2,2,1,1,1,2,2};
        Arrays.sort(arr);
        System.out.println(arr[arr.length/2]);
    }
}
