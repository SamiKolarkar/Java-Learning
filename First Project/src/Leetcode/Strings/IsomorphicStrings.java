package Leetcode.Strings;

public class IsomorphicStrings {
    public static void main(String[] args) {
        String s="@&*",t="pww";
        char[] arr=new char[128];
        boolean boolS=true,boolT=true;
        for (int i=0;i<s.length();i++) {
            if (arr[(int)s.charAt(i)]=='\0') {
                arr[(int)s.charAt(i)]=t.charAt(i);
            } else {
                if (arr[(int)s.charAt(i)]!=t.charAt(i)) {
                    boolS=false;
                    break;
                }
            }
        }
        char[] brr=new char[128];
        for (int i=0;i<t.length();i++) {
            if (brr[(int)t.charAt(i)]=='\0') {
                brr[(int)t.charAt(i)]=s.charAt(i);
            } else {
                if (brr[(int)t.charAt(i)]!=s.charAt(i)) {
                    boolT=false;
                    break;
                }
            }
        }
        System.out.println(boolS && boolT);
    }
}
