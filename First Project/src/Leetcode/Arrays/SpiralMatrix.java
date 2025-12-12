package Leetcode.Arrays;

import java.util.ArrayList;

public class SpiralMatrix {
    public static void main(String[] args) {
        int[][] arr={{1, 2, 3,4,5}, {6,7,8,9,10}, {11,12,13,14,15}};
        int maxr=arr.length-1,minr=0,maxc=arr[0].length-1,minc=0;
        ArrayList<Integer> nums=new ArrayList<>();
        //Spiral Print
        while (minr<=maxr && minc<=maxc) {
            //left to right
            for (int j=minc;j<=maxc;j++) {
                nums.add(arr[minr][j]);
            }minr++;
            if (minr>maxr || minc>maxc) break;
            //top to bottom
            for (int i=minr;i<=maxr;i++) {
                nums.add(arr[i][maxc]);
            }maxc--;
            if (minr>maxr || minc>maxc) break;
            //right to left
            for (int j=maxc;j>=minc;j--) {
                nums.add(arr[maxr][j]);
            }maxr--;
            if (minr>maxr || minc>maxc) break;
            //bottom to top
            for (int i=maxr;i>=minr;i--) {
                nums.add(arr[i][minc]);
            }minc++;
        }
        System.out.println(nums);
    }
}
