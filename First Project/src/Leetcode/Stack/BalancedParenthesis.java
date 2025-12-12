package Leetcode.Stack;

import java.util.Stack;

public class BalancedParenthesis {
    public static void main(String[] args) {
        Stack<Character> stemp=new Stack<>();
        String s="(]";
//        for (int i=0;i<s.length();i++) {
//            char temp=s.charAt(i);
//            if (temp=='(' || temp=='[' || temp=='{') {
//                stemp.push(s.charAt(i));
//            } else if (temp=='(' || temp=='[' || temp=='{'){
//                if (stemp.isEmpty()) break;
//                if (temp==')' && stemp.peek()=='(') stemp.pop();
//                else if (temp==']' && stemp.peek()=='[') stemp.pop();
//                else if (temp=='}' && stemp.peek()=='{') stemp.pop();
//                else break;
//            }
//        }
//        if (stemp.isEmpty()) System.out.println(">Balanced");
//        else System.out.println(">Not balanced");

        boolean check=true;
        for (char c:s.toCharArray()) {
            if (c=='(') stemp.push(')');
            else if (c=='[') stemp.push(']');
            else if (c=='{') stemp.push('}');
            else if (stemp.isEmpty() || c!=stemp.peek()) {
                check=false;break;
            }
        }
        if (check) System.out.println(">Balanced.");
        else System.out.println(">Unbalanced.");
    }
}
