package Assignments.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class Q_16 {
    public static void main(String[] args) {
        System.out.print(">Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int[] arr={2,5,6,4,3,7,10};
        int num1=0,num2=0,num3=0;
        for (int i=0;i<arr.length;i++) {
            int j=i+1,k=arr.length-1;
            boolean bool=false;
            while (j<k) {
                if (arr[i]+arr[j]+arr[k]<num) {
                    if (arr[j]<arr[k]) j++;
                    else k--;
                } else if (arr[i]+arr[j]+arr[k]>num) {
                    if (arr[j]<arr[k]) k--;
                    else j++;
                } else {
                    num1=arr[i];num2=arr[j];num3=arr[k];
                    bool=true;
                    break;
                }
            }
            if (bool) break;
        }
        System.out.println(num1+" "+num2+" "+num3);
    }
}
