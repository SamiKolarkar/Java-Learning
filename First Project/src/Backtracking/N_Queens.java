package Backtracking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class N_Queens {
    public static void printCombinations(int n,int i,ArrayList<List<String>> ans,
                                         ArrayList<String> temp,
                                         HashMap<Integer,Integer> hm) {
        if (i==n) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int j=0;j<n;j++) {
            if (!hm.containsValue(j)) {
                boolean check=true;
                for (int ele:hm.keySet()) {
                    if (Math.abs(i-ele)==Math.abs(j-hm.get(ele))) {
                        check=false;
                        break;
                    }
                }
                if (check) {
                    String s="";
                    for (int k=0;k<n;k++) {
                        if (k == j) s+="Q";
                        else s += ".";
                    }
                    hm.put(i,j);
                    temp.add(s);
                    printCombinations(n,i+1,ans,temp,hm);
                    temp.remove(temp.size()-1);
                    hm.remove(i);
                }
            }
        }
    }
    public static void main(String[] args) {
        int n=5;
        ArrayList<List<String>> ans=new ArrayList<>();
        printCombinations(n,0,ans,new ArrayList<>(),new HashMap<>());
        for (List ele:ans) {
            for (Object s:ele) System.out.println(s);
            System.out.println("------");
        }
    }
}
