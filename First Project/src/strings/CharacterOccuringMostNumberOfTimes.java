package strings;

import java.util.Scanner;

public class CharacterOccuringMostNumberOfTimes {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int[] arr=new int[26];
        for (int i=0;i<str.length();i++) {
            arr[(int)str.charAt(i)-97]+=1;
        }
        int mx=0,idx=0;
        for (int i=0;i<arr.length;i++) {
            mx=Math.max(arr[i],mx);
        }
        for (int i=0;i<arr.length;i++) {
            if (arr[i] == mx) System.out.println((char) i + 97);
        }
    }
}