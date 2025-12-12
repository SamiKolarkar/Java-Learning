package Leetcode.Strings;

public class CountVowelStringsInArray {
    public static boolean check(char x) {
        if (x=='a' || x=='A') return true;
        if (x=='e' || x=='E') return true;
        if (x=='i' || x=='I') return true;
        if (x=='o' || x=='O') return true;
        if (x=='u' || x=='U') return true;
        return false;
    }
    public static int count(String[] arr,int i,int j) {
        int count=0;
        for (int a=i;a<=j;a++) {
            if (arr[a]=="0") count++;
        }
        return count;
    }
    public static void main(String[] args) {
        String[] words={"aba","bcb","ece","aa","e"};
        int[][] queries={{0,2},{1,4},{1,1}};
        for (int i=0;i<words.length;i++) {
            int len=words[i].length();
            char first=words[i].charAt(0),end=words[i].charAt(len-1);
            if (check(first) && check(end)) words[i]="0";
            else words[i]="1";
        }
        int[] ans=new int[queries.length];
        for (int i=0;i<queries.length;i++) {
            int[] range=queries[i];
            ans[i]=count(words,range[0],range[range.length-1]);
        }
        for (int ele:ans) {
            System.out.println(ele);
        }
    }
}
