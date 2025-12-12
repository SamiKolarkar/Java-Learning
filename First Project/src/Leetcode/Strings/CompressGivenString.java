package Leetcode.Strings;

public class CompressGivenString {
    public static void main(String[] args) {
        String s="aaaabbcddeffg";
        char[] arr=s.toCharArray();
        StringBuilder ans=new StringBuilder();
        int i=0,j=0;
        while (j<s.length()) {
            if (arr[i]==arr[j]) j++;
            else {
                ans.append(arr[i]);
                if (j-i>1) {
                    ans.append(j-i);
                } i=j;
            }
        }
        ans.append(arr[i]);
        if (j-i>1) {
            ans.append(j-i);
        }
        for (int a=0;a<arr.length;a++) {
            if (a<ans.length()) arr[a] = ans.charAt(a);
            else arr[a]='\0';
        }
        for (char ele:arr) {
            System.out.print(ele);
        }
    }
}
