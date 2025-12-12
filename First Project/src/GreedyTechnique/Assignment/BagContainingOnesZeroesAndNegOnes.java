package GreedyTechnique.Assignment;

public class BagContainingOnesZeroesAndNegOnes {
    public static void main(String[] args) {
        int[] arr={3,4,1};
        int k=4;
        int ans=0;
        if (k>0) {
            if (k<arr[0]) {
                ans+=k;
                k=0;
            } else {
                ans+=arr[0];
                k-=arr[0];
            }
        }
        if (k>0) {
            if (k<arr[1]) k=0;
            else k-=arr[1];
        }
        if (k>0) {
            if (k<arr[2]) {
                ans-=k;
                k=0;
            } else {
                ans-=arr[2];
                k-=arr[2];
            }
        }
        System.out.println(ans);
    }
}
