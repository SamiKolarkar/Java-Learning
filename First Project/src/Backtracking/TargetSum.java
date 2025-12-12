package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class TargetSum {
    public static void findSum(int target,int i,int[] arr, ArrayList<List<Integer>> ans, ArrayList<Integer> temp) {
        if (target==0) {
            ArrayList<Integer> copy=new ArrayList<>();
            for (int ele:temp) copy.add(ele);
            ans.add(copy);
            return;
        }
        if (i==arr.length) return;
        temp.add(arr[i]);
        findSum(target-arr[i],i+1,arr,ans,temp);
        temp.remove(temp.size()-1);
        findSum(target,i+1,arr,ans,temp);
    }
    public static void main(String[] args) {
        int[] arr={1,2,1}; int target=3;
        ArrayList<List<Integer>> ans=new ArrayList<>();
        findSum(target,0,arr,ans,new ArrayList<>());
        for (List ele:ans) System.out.println(ele);
    }
}
