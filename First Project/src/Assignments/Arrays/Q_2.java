package Assignments.Arrays;

public class Q_2 {
    public static void main(String[] args) {
        int[] arr={21,2,23,15,23,53,1};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i]
                    != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println(largest+" "+secondLargest);
    }
}
