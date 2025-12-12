package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class GenerateBinaryStrings {
    public static void generate(int n, ArrayList<String> ans, String temp) {
        if (n==0) {
            ans.add(temp);
            return;
        }
        if (ans.size()==0) {
            generate(n-1,ans,temp+"0");
            generate(n-1,ans,temp+"1");
        } else {
            if (temp.charAt(temp.length()-1)=='1') generate(n-1,ans,temp+"0");
            else {
                generate(n-1,ans,temp+"0");
                generate(n-1,ans,temp+"1");
            }
        }
    }
    public static void main(String[] args) {
        System.out.print(">Enter length of binary strings : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<String> ans=new ArrayList<>();
        generate(n,ans,"");
        System.out.println(ans);
    }
}
