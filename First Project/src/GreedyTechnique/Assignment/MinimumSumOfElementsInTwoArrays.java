package GreedyTechnique.Assignment;

public class MinimumSumOfElementsInTwoArrays {
    public static void main(String[] args) {
        int[] a={5,1};
        int[] b={100,1};
//        int min=Integer.MAX_VALUE;
//        for (int i=0;i<a.length;i++) {
//            int temp=Integer.MAX_VALUE;
//            for (int j=0;j<b.length;j++) if (j!=i && temp>b[j]) temp=b[j];
//            min=Math.min(temp+a[i],min);
//        }
        int aMin=Integer.MAX_VALUE,aIdx=-1,aMin2=Integer.MAX_VALUE;
        int bMin=Integer.MAX_VALUE,bIdx=-1,bMin2=Integer.MAX_VALUE;
        for (int i=0;i<a.length;i++) {
            if (aMin>a[i]) {
                aMin2=aMin;
                aMin=a[i];
                aIdx=i;
            }
        }
        for (int j=0;j<b.length;j++) {
            if (bMin>b[j]) {
                bMin2=bMin;
                bMin=b[j];
                bIdx=j;
            }
        }
        if (aIdx==bIdx) {
            if (aMin+bMin2>bMin+aMin2) System.out.println(bMin+aMin2);
            else System.out.println(aMin+bMin2);
        } else System.out.println(aMin+bMin);
    }
}
