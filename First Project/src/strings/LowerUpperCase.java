package strings;

public class LowerUpperCase {
    public static void main(String[] args) {
        String s="Hello Programmer";
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        // The original string remains unchanged & a new
        // string is returned after every method
        String a="abc";
        String b="xyz";
        System.out.println(a.concat(b));
        System.out.println(a);
        a=a.concat(b);
        System.out.println(a);
    }
}
