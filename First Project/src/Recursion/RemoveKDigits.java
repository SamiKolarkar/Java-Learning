package Recursion;

public class RemoveKDigits {
    public static String removeLeadingZeroes(String num) {
        for (int i=0;i<num.length();i++) {
            if (num.charAt(i)!='0') return num.substring(i);
        }
        return "";
    }
    public static String compare(String s1,String s2) {
        s1=removeLeadingZeroes(s1); s2=removeLeadingZeroes(s2);
        if (s1.length()==s2.length()) return s1.compareTo(s2)<=0?s1:s2;
        else return s1.length()<s2.length()?s1:s2;
    }
    public static String findMin(String num,int k,String temp,int i) {
        if (i == num.length() || k == 0) {
            if (k == 0) {
                String curr=temp + num.substring(i);
                if (curr.length()!=0) return removeLeadingZeroes(curr);
                else return "";
            }
            if (temp.length()!=0) return removeLeadingZeroes(temp);
            else return "";
        }
        String take=findMin(num, k-1, temp, i+1);
        String skip=findMin(num, k, temp+num.charAt(i), i+1);
        return compare(take,skip);
    }
    public static void main(String[] args) {
        String num="10";
        int k=2;
        System.out.println(findMin(num,k,"",0));
    }
}
