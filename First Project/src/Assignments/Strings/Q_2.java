package Assignments.Strings;

import java.util.Scanner;

public class Q_2 {
    public static boolean checkvowel(char x) {
        if(x=='a' || x=='A') return true;
        if(x=='e' || x=='E') return true;
        if(x=='I' || x=='i') return true;
        if(x=='o' || x=='O') return true;
        if(x=='U' || x=='u') return true;
        return false;
    }
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int count=0;
        for (int i=0;i<str.length();i++) {
            if (!checkvowel(str.charAt(i))) {
                if ((str.charAt(i)>=65 && str.charAt(i)<=90) ||
                        (str.charAt(i)>=97 && str.charAt(i)<=122)) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
