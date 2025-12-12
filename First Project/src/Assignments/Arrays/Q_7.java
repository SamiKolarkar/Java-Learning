package Assignments.Arrays;

public class Q_7 {
    public static void main(String[] args) {
        int[] arr={21,2,23,15,23,53,1};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int thirdLargest= Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++) {
            if (arr[i]>largest) {
                thirdLargest=secondLargest;
                secondLargest=largest;
                largest=arr[i];
            }
        }
        System.out.println(largest+" "+secondLargest+" "+thirdLargest);
    }
}
