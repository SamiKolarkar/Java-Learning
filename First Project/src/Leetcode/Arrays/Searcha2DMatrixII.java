package Leetcode.Arrays;

public class Searcha2DMatrixII {
    public static void main(String[] args) {
        int target=12;
        int[][] arr={{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        int i=0,j=arr[0].length-1;
        boolean bool=false;
        while (i<arr.length && j>=0) {
            if (target==arr[i][j]) {
                bool=true;
                break;
            } else if (target>arr[i][j]) i++;
            else if (target<arr[i][j]) j--;
        }
        System.out.println(bool);
    }
}
