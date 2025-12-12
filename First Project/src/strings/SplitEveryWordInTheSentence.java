package strings;

import java.util.Scanner;

public class SplitEveryWordInTheSentence {
    public static void main(String[] args) {
        System.out.print(">Enter the sentence : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int i=0,j=0;
        while (j<s.length()) {
            if (s.charAt(j)!=' ') j++;
            else {
                System.out.println(s.substring(i,j));
                j++;i=j;
            }
        }
        System.out.println(s.substring(i,j));
    }
}
