package JavaPOE;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetImplementation {
    public static void main(String[] args) {
        TreeSet<String> ts=new TreeSet<>();
        ts.add("apple");
        ts.add("banana");
        ts.add("cherry");
        Iterator it=ts.iterator();
        while (it.hasNext()) System.out.println(it.next());
    }
}
