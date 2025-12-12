package Leetcode.Stack;

import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        int[] arr={1,3,2,1,8,6,3,4};
//        for (int i=0;i<arr.length;i++) {
//            boolean check=true;
//            for (int j=i+1;j<arr.length;j++) {
//                if (arr[i]<arr[j]) {
//                    arr[i]=arr[j];
//                    check=false;
//                    break;
//                }
//            }
//            if (check) arr[i]=-1;
//        }
        Stack<Integer> st=new Stack<>();
        for (int i=arr.length-1;i>=0;i--) {
            while (!st.isEmpty()) {
                if (st.peek()>arr[i]) {
                    int temp=arr[i];
                    arr[i]=st.peek();
                    st.push(temp);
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
