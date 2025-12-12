package Assignments.MultidimensionalArrays;

public class Q_2 {
    public static void main(String[] args) {
        int[][] a={{1,2,3},{4,5,6},{7,8,9}};
        int[][] b={{4,5,8},{0,0,8},{1,2,0}};
        for (int i=0;i<a.length;i++) {
            for (int j=0;j<a[0].length;j++) {
                a[i][j]=a[i][j]+b[i][j];
            }
        }
        for (int[] array:a) {
            for (int ele:array) {
                System.out.print(ele);
            }
            System.out.println();
        }
    }
}
