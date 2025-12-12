package GreedyTechnique;

public class IndianCoinChange {
    public static void main(String[] args) {
        int[] coins={1,5,10,20,50,100,200,500};
        int amount=800;
        int noOfCoins=0;
        int i=coins.length-1;
        while (amount>0) {
            if (amount<coins[i]) i--;
            amount-=coins[i];
            noOfCoins++;
        }
        System.out.println(noOfCoins);
    }
}
