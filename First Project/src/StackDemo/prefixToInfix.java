package StackDemo;

import java.util.Scanner;
import java.util.Stack;

public class prefixToInfix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String expression=sc.next();
        Stack<String> st=new Stack<>();
        for (int i=expression.length()-1;i>=0;i--) {
            char ele=expression.charAt(i);
            if (ele=='*' || ele=='-' || ele=='+' || ele=='/' || ele=='^') {
                String num1=st.pop();
                String num2=st.pop();
                st.push("("+num1+ele+num2+")");
            } else st.push(ele+"");
        }
        System.out.println(st.peek());
    }
}
