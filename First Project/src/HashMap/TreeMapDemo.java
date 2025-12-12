package HashMap;

import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {
        // Elements inserted are by default sorted based on the value of key
        TreeMap<String,Integer> tm=new TreeMap<>();
        tm.put("Sam",1);
        tm.put("David",4);
        tm.put("Albert",2);
        tm.put("John",9);
        System.out.println(tm);  // Since keys are string they are sorted based on ASCII values
    }
}
