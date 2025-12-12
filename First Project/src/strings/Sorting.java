package strings;

import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        String s="Hello World";
        char[] ch=s.toCharArray();
        for (char ele:ch) {
            System.out.print(ele);
        }
        System.out.println();
        Arrays.sort(ch);
        for (char ele:ch) {
            System.out.print(ele);
        }
        System.out.println();
        StringBuilder sb=new StringBuilder("Hi Programmer");
        char[] arr=sb.toString().toCharArray();
        for (char ele:arr) {
            System.out.print(ele);
        }
        System.out.println();
        Arrays.sort(arr);
        for (char ele:arr) {
            System.out.print(ele);
        }
        System.out.println();
    }
}
