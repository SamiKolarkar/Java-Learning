package Assignments.MultidimensionalArrays;

public class Q_4 {
    public static void main(String[] args) {
        int[][] arr={{1,3,4,6},{2,4,6,8},{3,5,6,8},{4,6,7,9}};
        int largest=Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++) {
            for (int j=0;j<arr[0].length;j++) {
                largest=Math.max(arr[i][j],largest);
            }
        }
        System.out.println(largest);
    }
}
