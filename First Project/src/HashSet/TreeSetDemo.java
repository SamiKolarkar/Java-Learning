package HashSet;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        // Elements are by default inserted in sorted order
        TreeSet<Integer> ts=new TreeSet<>();
        System.out.println(ts.size());
        ts.add(10);
        ts.add(21);
        ts.add(-1);
        ts.add(12);
        System.out.println(ts);
        System.out.println(ts.size());
        ts.remove(21);
        System.out.println(ts);
        System.out.println(ts.size());
        System.out.println(ts.contains(10));
    }
}
