package Assignments.MultidimensionalArrays;

import java.util.Scanner;

public class Q_11 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[][] arr = new int[num][num];
        int a = 1;
        int minr = 0, minc = 0, maxr = num - 1, maxc = num - 1;
        while (a<=num*num) {
            for (int j = minc; j <= maxc; j++) {
                arr[minr][j] = a;
                a++;
            }
            minr++;
            for (int i = minr; i <= maxr; i++) {
                arr[i][maxc] = a;
                a++;
            }
            maxc--;
            for (int j = maxc; j >= minc; j--) {
                arr[maxr][j] = a;
                a++;
            }
            maxr--;
            for (int i = maxr; i >= minr; i--) {
                arr[i][minc] = a;
                a++;
            }
            minc++;
        }
        for (int[] array : arr) {
            for (int ele : array) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}
