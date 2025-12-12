package Assignments.Arrays;

public class Q_17 {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 5, 6, 2, 3};
        int nRE = 0;
        // Method-I ---------->O(n**2) Complexity
//        for (int i = 0; i < arr.length; i++) {
//            boolean check = true;
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[j] == arr[i]) {
//                    check = false;
//                    break;
//                }
//            }
//            if (check) {
//                nRE = arr[i];
//                break;
//            }
//        }
        System.out.println(nRE);
    }
}
