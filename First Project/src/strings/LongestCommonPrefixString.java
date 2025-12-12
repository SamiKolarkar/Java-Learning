package strings;

public class LongestCommonPrefixString {
    public static String compare(String a,String b) {
        for (int i=a.length()-1;i>=0;i--) {
            for (int j=b.length()-1;j>=0;j--) {
                if (a.charAt(i)==b.charAt(j)) return b.substring(0,j+1);
            }
        }
        return a;
    }
    public static void main(String[] args) {
        String[] arr={"flow","flower", "flight"};
        // Method - 1
//        String comn=arr[0];
//        for (int i=1;i<arr.length;i++) {
//            comn=compare(comn,arr[i]);
//        }
//        System.out.println(comn);
        // Method - 2
        String s="";
        String ref=arr[0];
        for (int j=0;j<ref.length();j++) {
            char letter=ref.charAt(j);
            boolean check=true;
            for (int i=1;i<arr.length;i++) {
                if (arr[i].length()<=j && arr[i].charAt(j)!=letter) {
                    check=false;
                    break;
                }
            }
            if (check) s+=ref.charAt(j);
            else break;
        }
        System.out.println(s);
    }
}
