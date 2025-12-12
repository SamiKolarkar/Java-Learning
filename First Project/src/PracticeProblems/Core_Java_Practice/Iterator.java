package PracticeProblems.Core_Java_Practice;

import java.util.ArrayList;

public class Iterator {
    public static void main(String[] args) {
        int[] arr={2,4,3,3,65,2,5,3,6,8,3,5};
        ArrayList<Integer> arylst=new ArrayList<>();
        for (int num:arr) arylst.add(num);
        java.util.Iterator it=arylst.iterator();
        while (it.hasNext()) {
            System.out.print(it.next()+" ");
        }
        it.remove();
        System.out.println();
        it=arylst.iterator();
        while (it.hasNext()) {
            System.out.print(it.next()+" ");
        }
    }
}
