package DynamicPogramming;

public class frogJump {

    // I.Recursion
//    public static int findPaths(int[] heights,int i) {
//        if (i==heights.length-1) return 0;
//        if (i==heights.length-2) return Math.abs(heights[i]-heights[i+1]);
//        int path1=Math.abs(heights[i]-heights[i+1])+findPaths(heights,i+1);
//        int path2=Math.abs(heights[i]-heights[i+2])+findPaths(heights,i+2);
//        return Math.min(path1,path2);
//    }
//    public static void main(String[] args) {
//        int[] heights={2, 1, 3, 5, 4};
//        System.out.println(findPaths(heights,0));
//    }


    // II.DP
    //Memoization
//    public static int findPaths(int[] heights,int i,int[] dp) {
//        if (i==heights.length-1) return 0;
//        if (i==heights.length-2) dp[i]=Math.abs(heights[i]-heights[i+1]);
//        if (dp[i]!=0) return dp[i];
//        int path1=Math.abs(heights[i]-heights[i+1])+findPaths(heights,i+1,dp);
//        int path2=Math.abs(heights[i]-heights[i+2])+findPaths(heights,i+2,dp);
//        return dp[i]=Math.min(path1,path2);
//    }
//    public static void main(String[] args) {
//        int[] heights={7, 5, 1, 2, 6};
//        int[] dp=new int[heights.length];
//        System.out.println(findPaths(heights,0,dp));
//    }

    //Tabularization
//    public static void main(String[] args) {
//        int[] heights={2, 1, 3, 5, 4};
//        int n=heights.length;
//        int[] dp=new int[n];
//        dp[n-1]=0; dp[n-2]=Math.abs(heights[n-1]-heights[n-2]);
//        for (int i=n-3;i>=0;i--) {
//            int path1=Math.abs(heights[i]-heights[i+1])+dp[i+1];
//            int path2=Math.abs(heights[i]-heights[i+2])+dp[i+2];
//            dp[i]=Math.min(path1,path2);
//        }
//        System.out.println(dp[0]);
//    }
}
