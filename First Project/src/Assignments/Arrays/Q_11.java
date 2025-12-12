package Assignments.Arrays;

import java.util.ArrayList;

public class Q_11 {
    public static void main(String[] args) {
        int[] arr={21,15,23,15,23,21,1};
        ArrayList<Integer> nums=new ArrayList<>();
        for (int i=0;i<arr.length;i++) {
            if (!nums.contains(arr[i])) nums.add(arr[i]);
            else nums.remove((Integer) arr[i]);
        }
        System.out.println(nums);
    }
}
