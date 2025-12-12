package Backtracking;

import Recursion.ArrayTraversal;

import java.util.ArrayList;
import java.util.List;

public class ArrangementsOfArray {

    //  Brute Force---> Finding all Possible outcomes
    // static ArrayList<List<Integer>> ans=new ArrayList<>();
//    public static void findArrangements(ArrayList<Integer> arr, ArrayList<Integer> temp) {
//        if (arr.size()==0) {
//            ArrayList<Integer> demo=new ArrayList<>();
//            for (int k=0;k<temp.size();k++) demo.add(temp.get(k));
//            ans.add(demo);
//            return;
//        }
//        for (int i=0;i<arr.size();i++) {
//            ArrayList<Integer> remaining=new ArrayList<>();
//            for (int j=0;j<arr.size();j++) remaining.add(arr.get(j));
//            temp.add(arr.get(i));
//            remaining.remove(arr.get(i));
//            findArrangements(remaining,temp);
//            temp.remove(temp.size()-1);
//        }
//    }


    //Method-2 Backtracking
    static ArrayList<Integer> ans=new ArrayList<>();
    public static void findArrangements(ArrayList<Integer> arr, ArrayList<Integer> temp) {
        if (arr.size()==0) {
            ans.clear();
            for (int ele:temp) ans.add(ele);
            return;
        }
        for (int i=0;i<arr.size();i++) {
            if (temp.size()==0) {
                ArrayList<Integer> remaining=new ArrayList<>();
                for (int j=0;j<arr.size();j++) if (i!=j) remaining.add(arr.get(j));
                temp.add(arr.get(i));
                findArrangements(remaining,temp);
                temp.remove(temp.size()-1);
            } else {
                if (temp.get(temp.size()-1)>arr.get(i)) continue;
                else {
                    ArrayList<Integer> remaining=new ArrayList<>();
                    for (int j=0;j<arr.size();j++) if (i!=j) remaining.add(arr.get(j));
                    temp.add(arr.get(i));
                    findArrangements(remaining,temp);
                    temp.remove(temp.size()-1);
                }
            }
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>();
        arr.add(3);arr.add(1);arr.add(2);arr.add(3);arr.add(2);arr.add(-1);

        //Method - I
//        findArrangements(arr,new ArrayList<>());
//        for (int i=0;i<ans.size();i++) {
//            ArrayList<Integer> temp= (ArrayList<Integer>) ans.get(i);
//            boolean check=true;
//            for (int j=1;j<temp.size();j++) {
//                if (temp.get(j-1)>temp.get(j)) {
//                    check=false;break;
//                }
//            }
//            if (check) {
//                arr=temp;break;
//            }
//        }

        //Method-2
        findArrangements(arr,new ArrayList<>());
        arr=ans;
        System.out.println(arr);
    }
}
