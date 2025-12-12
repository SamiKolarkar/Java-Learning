package Recursion;

public class IncreasingSequencesOfLengthk {
    public static void PrintSequences(int n,int i,String s,int k) {
        if (i>n) {
            if (s.length()==k) System.out.println(s);
            return;
        }
        PrintSequences(n,i+1,s+i,k);
        PrintSequences(n,i+1,s,k);
    }
    public static void main(String[] args) {
        int n=6;
        int k=4;
        PrintSequences(n,1,"",k);
    }
}