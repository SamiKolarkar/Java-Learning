package strings;

public class StringBuilderInJava {
    public static void main(String[] args) {
    StringBuilder s=new StringBuilder("Hello World!");
    System.out.println(s.length());
    System.out.println(s.capacity());
    StringBuilder s1=new StringBuilder("Hey");
    System.out.println(s1.length());
    System.out.println(s1.capacity());
    System.out.println(s.compareTo(s1));
    System.out.println();
    }
}