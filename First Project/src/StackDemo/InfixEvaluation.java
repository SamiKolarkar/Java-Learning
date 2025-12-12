package StackDemo;

import java.util.Stack;

public class InfixEvaluation {
    public static int precedence(char opr) {
        if (opr=='*' || opr=='/') return 2;
        else if (opr=='+' || opr=='-') return 1;
        else return 0;
    }
    public static void main(String[] args) {
        Stack<Integer> numst=new Stack<>();
        Stack<Character> opst=new Stack<>();
        String s="9-5+3*4/6";
        for (char ch:s.toCharArray()) {
            if (ch>=48 && ch<=57) numst.push((int)ch-48);
            else if (opst.isEmpty()) opst.push(ch);
            else {
                if (precedence(opst.peek())>=precedence(ch)) {
                    int num2=numst.pop(),num1=numst.pop();
                    char temp=opst.pop();
                    if (temp=='-') numst.push(num1-num2);
                    else if (temp=='+') numst.push(num1+num2);
                    else if (temp=='*') numst.push(num1*num2);
                    else numst.push(num1/num2);
                }
                opst.push(ch);
            }
        }
        while (!opst.isEmpty()) {
            int num2=numst.pop(),num1=numst.pop();
            char temp=opst.pop();
            if (temp=='-') numst.push(num1-num2);
            else if (temp=='+') numst.push(num1+num2);
            else if (temp=='*') numst.push(num1*num2);
            else numst.push(num1/num2);
        }
        System.out.println(numst.pop());
    }
}
