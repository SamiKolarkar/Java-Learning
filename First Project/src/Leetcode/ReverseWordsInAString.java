package Leetcode;

import java.util.ArrayList;

public class ReverseWordsInAString {
    public static void reverse(ArrayList<String> arr) {
        int i=0,j=arr.size();
        while (i<j) {
            String temp=arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
        }
    }
    public static void main(String[] args) {
        String s=" the sky is blue ";
        ArrayList<String> al=new ArrayList<>();
        int i=0,j=0;
        while (j<s.length()) {
            if (s.charAt(i)!=' ' && j==s.length()-1) {
                al.add(s.substring(i,j));j++;
            } else if (s.charAt(i)==' ' && s.charAt(j)==' ') {
                i++;j++;
            } else {
                if (s.charAt(j)!=' ') j++;
                else {
                    al.add(s.substring(i,j));
                    i=j;
                }
            }
        }
        String ss="";
        for (i=0;i<al.size();i++) {
            if (i == al.size() - 1) ss = ss + al.get(i);
            else ss = ss + al.get(i) + " ";
        }
        System.out.println(ss.length());
    }
}
