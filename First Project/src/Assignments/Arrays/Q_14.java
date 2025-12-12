package Assignments.Arrays;

public class Q_14 {
    public static void main(String[] args) {
        int[] nums1={1,2,3};
        int[] nums2={2,5,6};
        int m=3,n=3;
        int[] ans=new int[m+n];
        int i=m-1,j=n-1,k=m+n-1;
        while (i>=0 && j>=0) {
            if (nums1[i]>=nums2[j]) {
                ans[k]=nums1[i];
                i--;k--;
            } else if (nums1[i]<nums2[j]) {
                ans[k]=nums2[j];
                j--;k--;
            }
        }
        while (i>=0) {
            ans[k]=nums1[i];
            i--;k--;
        }
        while (j>=0) {
            ans[k]=nums2[j];
            j--;k--;
        }
        for (int ele:ans) {
            System.out.print(ele+" ");
        }
    }
}
