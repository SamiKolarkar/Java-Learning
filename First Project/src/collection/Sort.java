package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;

public class Sort {
    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        for (int i=5;i>0;i--) {
            temp.add(i-5);
            arr.add(i);
        }
        System.out.println(arr);
        System.out.println(arr);
    }
}
