package Leetcode.Arrays;

public class SetMatrixZeroes {
    public static void main(String[] args) {
        int[][] arr = {{0, 1, 2, 0}, {3, 4, 5, 2}, {0, 3, 1, 5}};
        int m = arr.length, n = arr[0].length;
//        int[][] helper=new int[arr.length][arr[0].length];
//        for (int i=0;i<arr.length;i++) {
//            for (int j=0;j<arr[0].length;j++) {
//                helper[i][j]=arr[i][j];
//            }
//        }
//        for (int i=0;i<arr.length;i++) {
//            for (int j=0;j<arr[0].length;j++) {
//                if (helper[i][j]==0) {
//                    for (int a=0;a<arr[0].length;a++) {
//                        arr[i][a]=0;
//                    }
//                    for (int b=0;b< arr.length;b++) {
//                        arr[b][j]=0;
//                    }
//                }
//            }
//        }
        // Method II  O(m+n) Space Complexity
//        boolean[] row=new boolean[m];
//        boolean[] col=new boolean[n];
//        for (int i=0;i<m;i++) {
//            for (int j=0;j<n;j++) {
//                if (arr[i][j]==0) {
//                    row[i]=true;
//                    col[j]=true;
//                }
//            }
//        }
//        // set the 'true' rows to zero
//        for (int i=0;i<m;i++) {
//            if (row[i]) {
//                for (int j=0;j<n;j++) {
//                    arr[i][j]=0;
//                }
//            }
//        }
//        // set the true columns to zero
//        for (int j=0;j<n;j++) {
//            if (col[j]) {
//                for (int i=0;i<m;i++) {
//                    arr[i][j]=0;
//                }
//            }
//        }

        // Method III
        boolean zeroRow=false,zeroCol=false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i][0] == 0) zeroCol=true;
        }
        for (int j = 0; j < arr[0].length; j++) {
            if (arr[0][j] == 0) zeroRow=true;
        }
        // Mark 0's for the zero element of the matrix
        for (int i = 1; i < arr.length; i++) {
            for (int j = 1; j < arr[0].length; j++) {
                if (arr[i][j] == 0) {
                    arr[i][0] = 0;
                    arr[0][j] = 0;
                }
            }
        }
        // Make marked columns zero
        for (int j = 1; j < arr[0].length; j++) {
            if (arr[0][j]==0) {
                for (int i=1;i<arr.length;i++) {
                    arr[i][j]=0;
                }
            }
        }
        // Make marked rows zero
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0]==0) {
                for (int j=1;j<arr[0].length;j++) {
                    arr[i][j]=0;
                }
            }
        }
        // Make 0th row zero if rowZeroes is 'true'
        if (zeroRow) {
            for (int j=0;j<arr[0].length;j++) {
                arr[0][j]=0;
            }
        }
        // Make 0th column zero if colZeroes is 'true'
        if (zeroCol) {
            for (int i=0;i<arr.length;i++) {
                arr[i][0]=0;
            }
        }
        for (int[] array : arr) {
            for (int ele : array) {
                System.out.print(ele);
            }
            System.out.println();
        }
    }
}

