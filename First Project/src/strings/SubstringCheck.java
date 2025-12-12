package strings;

import java.util.ArrayList;

public class SubstringCheck {
    public static void main(String[] args) {
        ArrayList<String> arr=new ArrayList<>();
        String s="abcde";
        String[] words={"a","bb","acd","ace"};
        for (int i=0;i<words.length;i++) {
            int j=0,k=0;
            while (j<s.length() && k<words[i].length()) {
                if (words[i].charAt(k)==s.charAt(j)) k++;
                j++;
            }
            if (k==words[i].length()) arr.add(words[i]);
        }
        System.out.println(arr);
    }
}
