package HashSet;

import java.util.HashSet;

public class BasicHashSet {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        // TC = O(N) -> add(),remove(),contains(),size(),toArray(),clear()
        set.add(19);
        set.add(21);
        set.add(32);
        set.add(12);
        set.add(30);
        System.out.println(set);
        System.out.println(set.contains(12));
        System.out.println(set.size());
        set.add(41);
        System.out.println(set.size());
        System.out.println(set.remove(23));
        System.out.println(set.size());
        Object[] arr=set.toArray();
        for (Object ele:arr) System.out.print(ele+" ");
        // Unique elements only , No duplicates allowed -> Will be saved only once if explicitly tried to add duplicates
    }
}
