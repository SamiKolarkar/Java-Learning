package Leetcode.Recursion;

public class CountAndSay {
    public static String cas(int n) {
        if (n==1) return "1";
        String s=cas(n-1);
        String ans="";
        int i=0,j=0;
        while (j<s.length()) {
            if (s.charAt(i)==s.charAt(j)) j++;
            else {
                ans+=(j-i);
                ans+=s.charAt(i);
                i=j;j++;
            }
        }
        ans+=(j-i);
        ans+=s.charAt(i);
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(cas(2));
    }
}