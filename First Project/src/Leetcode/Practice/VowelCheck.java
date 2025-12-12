package Leetcode.Practice;

import java.util.HashSet;

public class VowelCheck {
    public static void main(String[] args) {
        HashSet<Character> hs=new HashSet<>();
        hs.add('a'); hs.add('e'); hs.add('i'); hs.add('o'); hs.add('u');
        hs.add('A'); hs.add('E'); hs.add('I'); hs.add('O'); hs.add('U');
        String query="kite",word="keti";
        int i=0,j=0;
        while (i<query.length() && j<word.length()) {
            char q=query.charAt(i),w=word.charAt(j);
            if (q!=w) {
                if (!hs.contains(q) && !hs.contains(w)) System.out.println(false);
            }
            i++;j++;
        }
        System.out.println(i==query.length() && j==word.length());
    }
}
