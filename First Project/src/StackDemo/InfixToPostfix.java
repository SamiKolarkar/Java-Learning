package StackDemo;

import java.util.Scanner;
import java.util.Stack;

public class InfixToPostfix {
    public static int precedence(char opr) {
        if (opr=='^') return 3;
        else if (opr=='*' || opr=='/') return 2;
        else if (opr=='+' || opr=='-') return 1;
        else return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String expression=sc.next();
        Stack<Character> st=new Stack<>();
        String result="";
        for (char ele:expression.toCharArray()) {
            System.out.println(st);
            if (48<=ele && ele<=57) result+=ele;
            else if (ele=='(') st.push(ele);
            else if (ele==')') {
                char item=st.pop();
                while (item!='(') {
                    result+=item;
                    item=st.pop();
                }
            } else {
                if (st.peek()=='(') result+=" ";
                char item=st.peek();
                while (precedence(ele)<=precedence(item)) {
                    result+=item;
                    item=st.pop();
                }
                st.push(ele);
            }
        }
        System.out.println(result);
    }
}
