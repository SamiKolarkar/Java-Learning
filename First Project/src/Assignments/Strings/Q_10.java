package Assignments.Strings;

public class Q_10 {
    public static String compare(String a,String b) {
        int i=0,j=0;
        while (i<a.length() && j<b.length()) {
            if (a.charAt(i)>b.charAt(j)) return a;
            else if (a.charAt(i)<b.charAt(j)) return b;
            else {
                i++;j++;
            }
        }
        if (i<a.length()) return a;
        else if (j<b.length()) return b;
        return "";
    }
    public static void main(String[] args) {
        String str="Hello World I am learning Java";
        String mx="";
        int i=0,j=0;
        while (j<str.length()) {
            if (j==str.length()-1) {
                mx=compare(mx,str.substring(i,j+1));
            }
            if (str.charAt(j)!=' ') j++;
            else {
                mx=compare(mx,str.substring(i,j));
                j++;i=j;
            }
        }
        System.out.println(mx);
    }
}
