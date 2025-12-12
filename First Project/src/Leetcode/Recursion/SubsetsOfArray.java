package Leetcode.Recursion;
import java.util.*;

public class SubsetsOfArray {
    static List<List<Integer>> arr=new ArrayList<>();
    public static void subsets(int[] arr1,int i,ArrayList<Integer> ans){
        if (i==arr1.length) {
            ArrayList<Integer> extra=new ArrayList<>();
            for (int x=0;x<ans.size();x++) {
                extra.add(ans.get(x));
            }
            arr.add(extra);
            return;
        }
        subsets(arr1,i+1,ans);
        ans.add(arr1[i]);
        subsets(arr1,i+1,ans);
        ans.remove(ans.size()-1);
    }
    public static void main(String[] args) {
        int[] arr1={1,2,3};
        ArrayList<Integer> temp=new ArrayList<>();
        subsets(arr1,0,temp);
        System.out.println(arr);
    }
}