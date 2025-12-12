package Leetcode;

import java.util.ArrayList;
import java.util.List;

public class PacificAtlanticWaterFlow {
    public static boolean pacific(int[][] island,int i,int j,boolean[][] flow) {
        boolean left=true,top=true;
        for (int row=i;row>=1;row--) {
            if (island[row][j]<island[row-1][j]) {
                top=false;
                break;
            }
            if (flow[row][j]) break;
        }
        for (int col=j;col>=1;col--) {
            if (island[i][col]<island[i][col-1]) {
                left=false;
                break;
            }
            if (flow[i][col]) break;
        }
        if (!top && !left) return false;
        return true;
    }
    public static boolean atlantic(int[][] island,int i,int j,boolean[][] flow) {
        boolean right=true,bottom=true;
        for (int row=i;row<island.length-1;row++) {
            if (island[row][j]<island[row+1][j]) {
                right=false;
                break;
            }
            if (flow[row][j]) break;
        }
        for (int col=j;col<island[0].length-1;col++) {
            if (island[i][col]<island[i][col+1]) {
                bottom=false;
                break;
            }
            if (flow[i][col]) break;
        }
        if (!right && !bottom) return false;
        return true;
    }
    public static void main(String[] args) {
        int[][] island={{3,6,5},{4,1,3},{4,2,1}};
        ArrayList<List<Integer>> ans=new ArrayList<>();
        boolean[][] flow=new boolean[island.length][island[0].length];
        for (int i=0;i<island.length;i++) {
            for (int j=0;j<island[i].length;j++) {
                if (pacific(island,i,j,flow) && atlantic(island,i,j,flow)) {
                    flow[i][j]=true;
                    ArrayList<Integer> temp=new ArrayList<>();
                    temp.add(i); temp.add(j);
                    ans.add(temp);
                }
            }
        }
        System.out.println(ans);
    }
}
