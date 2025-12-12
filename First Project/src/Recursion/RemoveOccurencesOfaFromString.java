package Recursion;

public class RemoveOccurencesOfaFromString {
    public static void remove(String s,int i,String newS){
        if (i==s.length()) {
            System.out.println(newS);
            return;
        }
        if (s.charAt(i)!='a') remove(s,i+1,newS+s.charAt(i));
        else remove(s,i+1,newS);
    }
    public static void main(String[] args) {
        String s="Sami Kolarkar";
        remove(s,0,"");
    }
}
