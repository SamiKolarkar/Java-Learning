package Assignments.Strings;

public class Q_8 {
    public static boolean check(String s) {
        boolean bool=true;
        for (int i=0;i<s.length();i++) {
            if (!vowel(s.charAt(i))) {
                bool = false;break;
            }
        }
        return bool;
    }
    public static boolean vowel(char x) {
        if (x=='a' || x=='A') return true;
        if (x=='e' || x=='E') return true;
        if (x=='i' || x=='I') return true;
        if (x=='o' || x=='O') return true;
        if (x=='u' || x=='U') return true;
        return false;
    }
    public static void main(String[] args) {
        String s="Hello,World";
        int count=0;
        for (int i=0;i<s.length();i++) {
            for (int j=i;j<s.length();j++) {
                String substring=s.substring(i,j+1);
                if (check(substring)) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
