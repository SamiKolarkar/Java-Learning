package Assignments.Arrays;

import java.util.ArrayList;

public class Q_4 {
    public static void main(String[] args) {
        int[] arr = {56, 62, 8, 19, 57, 19, 8, 12, 26, 64};
//        for (int i=0;i<arr.length;i++) {
//            for (int j=i+1;j<arr.length;j++) {
//                if (arr[i]==arr[j]) {
//                    System.out.print(arr[i]+" ");
//                    break;
//                }
//            }
//        }
        ArrayList<Integer> nums=new ArrayList<>();
        for (int i=0;i< arr.length;i++) {
            if (!nums.contains(arr[i])) {
                nums.add(arr[i]);
            } else if (nums.contains(arr[i])) {
                System.out.print(arr[i]+" ");
            }
        }
    }
}