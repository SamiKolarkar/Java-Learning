package PracticeProblems.Core_Java_Practice;

public class varargs {
    public static void print(int counter,String... msg) {
        for (int i=0;i<counter;i++) {
            for (String s:msg) {
                System.out.println(s+"***");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
//        String[] temp={"Hi",",","I","am","learning","Java","in","depth"};
//        print(temp);
        print(2,"Hi",",","I","am","learning","Java","in","depth");
    }
}
