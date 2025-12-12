package strings;

public class DeleteAndInsert {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("abcdef");
//        sb.deleteCharAt(2);
//        System.out.println(sb);
//        System.out.println(sb.charAt(2));\
        sb.append("xyz");
        System.out.println(sb);
        sb.delete(2,5);
        System.out.println(sb);
        sb.insert(2,'g');
        System.out.println(sb);
        sb.insert(2,67);
        System.out.println(sb);
        sb.insert(2,true);
        System.out.println(sb);
        sb.insert(2,"hello");
        System.out.println(sb);
    }
}
