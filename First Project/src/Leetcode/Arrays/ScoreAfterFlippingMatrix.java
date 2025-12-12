package Leetcode.Arrays;

public class ScoreAfterFlippingMatrix {
    public static void main(String[] args) {
        int[][] arr = {{0}};
        int m = arr.length, n = arr[0].length;
        //Put 1 at 0th position of every row
        for (int i = 0; i < m; i++) {
            if (arr[i][0] == 0) {
                for (int j = 0; j < n; j++) { //flip row
                    if (arr[i][j] == 0) arr[i][j] = 1;
                    else arr[i][j] = 0;
                }
            }
        }
        // flip those columns whose (no of 0's > no of 1's)
        for (int j = 1; j < n; j++) {
            int noOfZeroes = 0, noOfOnes = 0;
            for (int i = 0; i < m; i++) {
                if (arr[i][j] == 0) noOfZeroes++;
                else noOfOnes++;
            }
            if (noOfZeroes > noOfOnes) { //flip that column
                for (int i = 0; i < m; i++) {
                    if (arr[i][j] == 0) arr[i][j] = 1;
                    else arr[i][j] = 0;
                }
            }
        }
        int score = 0;
        int factor = 1;
        for (int j = n - 1; j >= 0; j--) {
            for (int i = 0; i < m; i++) {
                score += (arr[i][j] * factor);
            }
            factor *= 2;
        }
        System.out.println(score);
    }
}