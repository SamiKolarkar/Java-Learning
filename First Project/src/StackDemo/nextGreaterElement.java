package StackDemo;

import java.util.Stack;

public class nextGreaterElement {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        int[] arr={3,1,4,5,2};

        //Method-1
//        for (int i=arr.length-1;i>=0;i--) {
//            while (!st.isEmpty() && st.peek()<=arr[i]) st.pop();
//            if (st.isEmpty()) {
//                st.push(arr[i]);
//                arr[i]=-1;
//            } else {
//                int temp=st.peek();
//                st.push(arr[i]);
//                arr[i]=temp;
//            }
//        }

        //Method-2
        for (int i=0;i<arr.length;i++) {
            while (!st.isEmpty() && arr[st.peek()]<arr[i]) {
                arr[st.pop()]=arr[i];
            }
            st.push(i);
        }
        while (!st.isEmpty()) arr[st.pop()]=-1;
        for (int ele:arr) System.out.print(ele+" ");
    }
}