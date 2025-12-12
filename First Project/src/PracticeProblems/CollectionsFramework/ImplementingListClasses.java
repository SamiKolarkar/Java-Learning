package PracticeProblems.CollectionsFramework;

import java.util.ArrayList;
import java.util.Arrays;

public class ImplementingListClasses {
    public static void main(String[] args) {
        Integer[] temp={1,4,5,13,3,1};
        ArrayList<Integer> arr=new ArrayList<>(Arrays.asList(temp));
        System.out.println(arr);
        arr.remove(1);
        arr.remove(Integer.valueOf(1));
        System.out.println(arr);
    }
}
