package GreedyTechnique;

import java.util.ArrayList;
import java.util.Arrays;

public class LoadingContainers {
    public static void main(String[] args) {
        int[] weights={50,10,30,20,60,5};
        int c=100;
        ArrayList<Integer> ans=new ArrayList<>();
        Arrays.sort(weights);
        for (int weight:weights) {
            if (weight<=c) {
                c-=weight;
                ans.add(weight);
            }
        }
        System.out.println(ans);
    }
}
