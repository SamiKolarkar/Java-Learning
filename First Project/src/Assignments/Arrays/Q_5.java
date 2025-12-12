package Assignments.Arrays;

public class Q_5 {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 6, 7};
        int missing=1;
        for (int i=0;i<arr.length;i++) {
            if (missing!=arr[i]) {
                System.out.println(missing);
                break;
            } else {
                missing++;
            }
        }
    }
}
