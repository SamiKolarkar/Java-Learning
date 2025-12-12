package Leetcode.Arrays;

public class MergeSortedArray {
    public static void main(String[] args) {
        int[] nums1 = {1, 3, 4, 0, 0};
        int[] nums2 = {2, 5};
        int m = 3, n = 2;
        int i = m - 1, j = n - 1, k = (m + n) - 1;
        while (j >= 0) {
            if (i>=0 && nums1[i]>nums2[j]) {
                nums1[k]=nums1[i];
                k--;i--;
            } else {
                nums1[k]=nums2[j];
                j--;k--;
            }
        }
        for (int ele : nums1) {
            System.out.print(ele + " ");
        }
    }
}
