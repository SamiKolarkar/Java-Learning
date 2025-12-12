package AdvanceSorting;

public class MergeTwoSortedArrays {
    public static void print(int[] arr) {
        for(int ele:arr) System.out.print(ele+" ");
    }
    public static void merge(int[] a,int[] b,int[] c) {
        int i=0,j=0,k=0;
        while (i<a.length && j<b.length) {
            if (a[i]<b[j]) {
                c[k]=a[i];
                i++;k++;
            } else {
                c[k]=b[j];
                j++;k++;
            }
        }
        while (i<a.length) c[k++]=a[i++];
        while (j<b.length) c[k++]=b[j++];
    }
    public static void main(String[] args) {
        int[] a={10,30,50,60,80,90};
        int[] b={21,42,72,78};
        print(a);
        System.out.println();
        print(b);
        System.out.println();
        int[] c=new int[a.length+b.length];
        merge(a,b,c);
        print(c);
    }
}
