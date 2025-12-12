package Leetcode.Stack;

import java.util.Stack;

public class NextSmallerElement {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        int[] arr={2,1,5,6,2,3};
        int[] result=new int[arr.length];
        for (int i=arr.length-1;i>=0;i--) {
            while (!st.isEmpty() &&  st.peek()>=arr[i]) st.pop();
            if (st.isEmpty()) result[i]=-1;
            else result[i]=st.peek();
            st.push(arr[i]);
        }
        for (int ele:result) System.out.print(ele+" ");
    }
}
