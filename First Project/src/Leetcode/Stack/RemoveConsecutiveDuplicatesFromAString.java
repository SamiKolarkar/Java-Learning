package Leetcode.Stack;

import java.util.Stack;

public class RemoveConsecutiveDuplicatesFromAString {
    public static void main(String[] args) {
        String s="aaabbc";
        Stack<Character> stemp=new Stack<>();
        for (int i=0;i<s.length();i++) {
            if (stemp.isEmpty() || stemp.peek()!=s.charAt(i)) stemp.push(s.charAt(i));
            else if (stemp.peek()==s.charAt(i)) stemp.pop();
        }
        s="";
        while (!stemp.isEmpty()) s=stemp.pop()+s;
        System.out.println(s);
    }
}
