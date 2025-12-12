package Recursion;

import java.util.ArrayList;

public class Subsets {
    static ArrayList<String> arr=new ArrayList<>();
    public static void subsets(String s,int i,String ans){
        if (i==s.length()) {
            arr.add(ans);
            return;
        }
        subsets(s,i+1,ans); // Not take
        subsets(s,i+1,ans+s.charAt(i)); // Take
    }
    public static void main(String[] args) {
        String s="abc";
        subsets(s,0,"");
        System.out.println(arr);
    }
}
