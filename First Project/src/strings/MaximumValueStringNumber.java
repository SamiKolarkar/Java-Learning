package strings;

public class MaximumValueStringNumber {
    public static String purify(String s) {
        for (int i=0;i<s.length();i++) {
            if (s.charAt(i)!=48) return s.substring(i);
        }
        return s;
    }
    public static String compare(String a,String b) {
        String s=purify(a),t=purify(b);
        if (s.length()>t.length()) return a;
        if (s.length()<t.length()) return b;
        for (int i=0;i<s.length();i++) {
            if (s.charAt(i)!=t.length()) {
                if (s.charAt(i)>t.charAt(i)) return a;
                else return b;
            }
        }
        if (a.length()>=b.length()) return a;
        else return b;
    }
    public static void main(String[] args) {
        String[] arr={"0099","000081","45465464841468456164663"};
        String string=arr[0];
        for (int i=1;i<arr.length;i++) {
            string=compare(string,arr[i]);
        }
        System.out.println(string);
    }
}