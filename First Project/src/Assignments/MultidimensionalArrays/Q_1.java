package Assignments.MultidimensionalArrays;

public class Q_1 {
    public static void main(String[] args) {
        int[][] arr=new int[5][5];
        for (int i=0;i<arr.length;i++) {
            for (int j=0;j<arr[0].length;j++) {
                arr[i][j]=10;
            }
        }
        for (int[] array:arr) {
            for (int ele:array) {
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
