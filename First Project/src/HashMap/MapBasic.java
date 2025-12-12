package HashMap;

import java.util.HashMap;
import java.util.HashSet;

public class MapBasic {
    public static void main(String[] args) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(1, 2);
        hm.put(2, 3);
        hm.put(3, 4);
        hm.put(4, 5);
        System.out.println(hm);
        System.out.println(hm.size());
        System.out.println(hm.containsKey(1));
        System.out.println(hm.containsValue(1));
        hm.put(1, 8);
        System.out.println(hm);
        hm.put(9, 8);
        System.out.println(hm);
        System.out.println(hm.get(2));
        System.out.println(hm.size());
        System.out.println(hm.remove(2));
        System.out.println(hm.remove(3,4));
        System.out.println(hm.size());
        System.out.println(hm);
        for (Object key:hm.keySet()) System.out.print(hm.get(key)+" ");
        System.out.println();
        System.out.println(hm.values());
        for (Object ele:hm.entrySet()) System.out.print(ele+" ");
    }
}
