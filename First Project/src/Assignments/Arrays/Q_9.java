package Assignments.Arrays;

public class Q_9 {
    public static void main(String[] args) {
        int[] arr={10,20,30,40};
        int sum_even=0,sum_odd=0;
        for (int i=0;i<arr.length;i++) {
            if (i%2==0) sum_even+=arr[i];
            else sum_odd+=arr[i];
        }
        System.out.println(">The difference is : "+Math.abs(sum_even-sum_odd));
    }
}
