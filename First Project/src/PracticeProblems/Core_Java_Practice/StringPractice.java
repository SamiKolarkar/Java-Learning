package PracticeProblems.Core_Java_Practice;

public class StringPractice {
    public static void main(String[] args) {
        String s="I love India and India is the best country.";
        StringBuilder sb=new StringBuilder(s);
        sb.replace(7,13,"Saudi Arabia ");
        System.out.println(sb);
    }
}
