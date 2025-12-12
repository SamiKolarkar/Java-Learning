package Leetcode.Stack;

import java.util.Stack;

public class StockSpanProblem {
    public static void main(String[] args) {
        int[] arr={100,80,60,70,60,75,85};
        int[] result=new int[arr.length];
//        result[0]=0;
//        for (int i=1;i<arr.length;i++) {
//            int count=1;
//            for (int j=i;j>=0;j--) {
//                if (arr[i]<arr[j]) break;
//                count++;
//            }
//            result[i]=count;
//        }
        Stack<Integer> st=new Stack<>();
        result[0]=1;
        st.push(0);
        for (int i=1;i<arr.length;i++) {
            while (!st.isEmpty() && arr[st.peek()]<=arr[i]) st.pop();
            if (st.isEmpty()) result[i]=i+1;
            else result[i]=i-st.peek();
            st.push(i);
        }
        for (int ele:result) System.out.print(ele+" ");
    }
}
