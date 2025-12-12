package Assignments.MultidimensionalArrays;

public class Q_5 {
    public static void main(String[] args) {
        int[][] arr={{1,3,5,7},{3,4,7,8},{1,4,12,3}};
        int row=-1,sum=0;
        for (int i=0;i<arr.length;i++) {
            int curr_sum=0;
            for (int j=0;j<arr[0].length;j++) {
                curr_sum+=arr[i][j];
            }
            if (curr_sum>sum) {
                sum=curr_sum;
                row=i;
            }
        }
        System.out.println(row);
    }
}
