package Leetcode.Stack;

import java.util.Stack;

public class PreviousGreaterElement {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        int[] arr={1,3,2,5};
        for (int i=0;i<arr.length;i++) {
            while (!st.isEmpty()) {
                if (st.peek() > arr[i]) {
                    int temp = arr[i];
                    arr[i] = st.peek();
                    st.push(arr[i]);
                    break;
                }
                st.pop();
            }
            if (st.isEmpty()) {
                st.push(arr[i]);
                arr[i]=-1;
            }
        }
        for (int ele:arr) System.out.print(ele+" ");
    }
}
