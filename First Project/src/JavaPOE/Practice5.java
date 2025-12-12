package JavaPOE;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class Practice5 {
    public static void main(String[] args) {
        HashSet<Integer> hs=new HashSet<>();
        hs.add(10);hs.add(20);hs.add(30);
        System.out.println(hs);
        Iterator it= hs.iterator();
        while (it.hasNext()) System.out.print(it.next()+" ");
        System.out.println();
        HashMap<Integer,String> hm=new HashMap<>();
        hm.put(1,"s");
        hm.put(2,"d");
        for (int ele:hm.keySet()) System.out.print(hm.get(ele)+" ");
    }
}
