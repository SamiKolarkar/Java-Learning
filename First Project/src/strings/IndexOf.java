package strings;

public class IndexOf {
    public static void main(String[] args) {
        String s="Hello Programmer";
        System.out.println(s.indexOf('k'));
//        System.out.println(returnIndex(s,'k'));
        System.out.println(s.lastIndexOf('r'));
//        System.out.println(returnLastIndex(s,'r'));

        String a="abc",b="dbc";
        System.out.println(a.compareTo(b));

        String c="Physics Wallah Skills";
        System.out.println(c.contains("lah"));
        System.out.println(c.startsWith("Phy"));
        System.out.println(c.endsWith("ls"));
    }
//    public static int returnLastIndex(String arr,char x) {
//        for (int i = arr.length()-1;i>=0;i++) {
//            if (arr.charAt(i) == x) return i;
//        }
//        return -1;
//    }
//    public static int returnIndex(String arr,char x) {
//        for (int i = 0; i < arr.length(); i++) {
//            if (arr.charAt(i) == x) return i;
//        }
//        return -1;
//    }
}
