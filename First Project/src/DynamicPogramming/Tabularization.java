package DynamicPogramming;

public class Tabularization {
    public static void main(String[] args) {
        int n=2;
        if (n<=0) System.out.println(n);
        else {
            int[] table=new int[n+1];
            table[0]=0; table[1]=1;
            int i=2;
            while (i<=n) {
                table[i]=table[i-1]+table[i-2];
                i++;
            }
            System.out.println(table[n]);
        }
    }
}
