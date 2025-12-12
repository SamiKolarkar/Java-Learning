package strings;

public class Interning {
    public static void main(String[] args) {
        String s="Programmer";
        // Programmer ---> Developer
        // s.charAt(0)='D'; -----> Error Dega
        s="Developer";
        String t="Programmer";
        System.out.println(t);
        System.out.println(s);
    }
}
