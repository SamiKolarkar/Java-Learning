package StackDemo;

import java.util.Scanner;
import java.util.Stack;

public class postfixToPrefix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String expression=sc.next();
        Stack<String> st=new Stack<>();
        for (char ele:expression.toCharArray()) {
            if (ele=='*' || ele=='-' || ele=='+' || ele=='/' || ele=='^') {
                String num2=st.pop();
                String num1=st.pop();
                st.push(ele+num1+num2);
            } else st.push(ele+"");
        }
        System.out.println(st.peek());
    }
}
