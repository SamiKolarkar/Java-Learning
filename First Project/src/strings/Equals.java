package strings;

public class Equals {
    public static void main(String[] args) {
        String a="abcxyz";
        String b="abcxyz";
        String d=new String(a);
        String c="abc";
        c=c+"xyz";
        System.out.println(a==d);
        System.out.println(a.equals(d));
    }
}
