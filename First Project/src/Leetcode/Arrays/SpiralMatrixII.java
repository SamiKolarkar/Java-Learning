package Leetcode.Arrays;

public class SpiralMatrixII {
    public static void main(String[] args) {
        int n = 4;
        int[][] arr = new int[n][n];
        int maxr=n-1,minr=0,maxc=n-1,minc=0;
        //Spiral Print
        int i=1;
        while (i<=n*n) {
            //left to right
            for (int a=minc;a<=maxc;a++) {
                arr[minr][a]=i;
                i++;
            }minr++;
            //top to bottom
            for (int a=minr;a<=maxr;a++) {
                arr[a][maxc]=i;
                i++;
            }maxc--;
            //right to left
            for (int a=maxc;a>=minc;a--) {
                arr[maxr][a]=i;
                i++;
            }maxr--;
            //bottom to top
            for (int a=maxr;a>=minr;a--) {
                arr[a][minc]=i;
                i++;
            }minc++;
        }
        for (int[] ele:arr) {
            for (int x:ele) {
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
}
