package strings;

import java.util.Scanner;

public class CountVowelsInAString {
    public static void main(String[] args) {
        System.out.print(">Enter the String : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int count=0;
        for (int i=0;i<s.length();i++) {
            if (isvowel(s.charAt(i))==true) count++;
        }
        System.out.println(">There are "+count+" vowels ");
    }
    public static boolean isvowel(char x) {
        if (x=='a' || x=='A') return true;
        if (x=='e' || x=='E') return true;
        if (x=='i' || x=='I') return true;
        if (x=='o' || x=='O') return true;
        if (x=='u' || x=='U') return true;
        return false;
    }
}
