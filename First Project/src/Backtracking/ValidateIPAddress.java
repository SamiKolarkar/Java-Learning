package Backtracking;
import java.util.ArrayList;

public class ValidateIPAddress {
    public static void findIPAddresses(String digits, int i,
                                       ArrayList<String> ans, String temp,
                                       int length,String curr) {
        if (length==0) return;
        if (curr.length()==3) {
            int num=Integer.parseInt(curr);
            if (0<=num && num<=255) {
                ans.add(temp);
            }
            return;
        }
        if (digits.charAt(i)=='0') {
            temp=temp+digits.substring(i,i+1)+'.';
            curr="0";
            findIPAddresses(digits, i+1, ans, temp, length-i-1,curr);
            return;
        }
        for (int j=i;j<i+3;j++) {
            temp+=digits.substring(i,j+1)+'.';
            String currNum=digits.substring(i,j+1);
            if (valid(currNum)) findIPAddresses(digits, j+1, ans, temp,
                    length-j-1,currNum);
        }
    }
    public static boolean valid(String num) {
        if (num.length()!=0) {
            int number=Integer.parseInt(num);
            if (0<=number && number<=255) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        String digits="25525511135";
        ArrayList<String> ans=new ArrayList<>();
        findIPAddresses(digits,0,ans,"",digits.length(),"");
        System.out.println(ans);
    }
}
