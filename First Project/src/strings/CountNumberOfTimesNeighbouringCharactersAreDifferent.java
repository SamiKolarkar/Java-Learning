package strings;

import java.util.Scanner;

public class CountNumberOfTimesNeighbouringCharactersAreDifferent {
    public static void main(String[] args) {
        System.out.print(">Enter the string : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int count=0;
        for (int i=1;i<s.length();i++) {
            if (s.charAt(i-1)!=s.charAt(i)) count++;
        }
        System.out.println(count);
    }
}
