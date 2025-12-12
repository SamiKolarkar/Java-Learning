package Assignments.Strings;

import java.util.Arrays;

public class Q_9 {
    public static void main(String[] args) {
        String a="abc",b="acb";
        if (a.length()!=b.length()) System.out.println(">Not a valid anagram.");
        else {
            char[] arr=a.toCharArray();
            Arrays.sort(arr);
            char[] brr=b.toCharArray();
            Arrays.sort(brr);
            boolean bool=true;
            for (int i=0;i<arr.length;i++) {
                if (!(arr[i]==brr[i])) {
                    bool=false;break;
                }
            }
            if (bool) System.out.println(">Valid Anagram.");
            else System.out.println(">Invalid Anagram");
        }
    }
}
