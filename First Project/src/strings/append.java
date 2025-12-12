package strings;

public class append {
    public static void main(String[] args) {
        StringBuilder s=new StringBuilder("Abc");
        System.out.println(s);
        s.append(35);
        System.out.println(s);
        s.append('*');
        System.out.println(s);
        s.append("xyz");
        System.out.println(s);
        char[] ch={'r','a','g'};
        s.append(ch);
        System.out.println(s);
//        int[] arr={1,2,3,4};-------->Does not work , it appends addresses
//        s.append(arr);
        StringBuilder sb=new StringBuilder("pqr");
        s.append(sb);
        System.out.println(s);
        // s+="pqr";-------->Does not works
    }
}
