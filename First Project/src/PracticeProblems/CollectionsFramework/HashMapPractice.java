package PracticeProblems.CollectionsFramework;

import java.util.*;

public class HashMapPractice {
    public static void main(String[] args) {
        HashMap<String,Integer> hm=new HashMap<>();
        hm.put("Shaun",12);
        hm.put("Freck",23);
        hm.put("Alice",34);
        System.out.println(hm);
        Set<Map.Entry<String,Integer>> entrySet=hm.entrySet();
        System.out.println(entrySet);
        int[] arr={1,32};
        System.out.println(Arrays.hashCode(arr));
    }
}
