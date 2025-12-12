package StackDemo;

import java.util.Scanner;
import java.util.Stack;

public class postfixToInfix {
    public static void main(String[] args) {
        Stack<String> st=new Stack<>();
        Scanner sc=new Scanner(System.in);
        String expression=sc.next();
        for (char ele:expression.toCharArray()) {
            if (ele=='-' || ele=='+' || ele=='*' || ele=='/' || ele=='^') {
                String num2=st.pop();
                String num1=st.pop();
                st.push("("+num1+ele+num2+")");
            }
            else st.push(ele+"");
        }
        System.out.println(st.peek());
    }
}
