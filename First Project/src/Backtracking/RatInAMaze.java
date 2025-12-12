package Backtracking;

import java.util.ArrayList;

public class RatInAMaze {
    public static void findPaths(int[][] maze, int i,int j, int n,boolean[][] visited,String temp, ArrayList<String> ans) {
        if (i>=n || j>=n || i<0 || j<0) return;
        if (maze[i][j]==0 || visited[i][j]) return;
        if (i==n-1 && j==n-1) {
            ans.add(temp);
            return;
        }
        visited[i][j]=true;
        findPaths(maze, i+1, j, n, visited, temp+'D', ans);
        visited[i][j]=false;

        visited[i][j]=true;
        findPaths(maze, i, j-1, n, visited, temp+'L', ans);
        visited[i][j]=false;

        visited[i][j]=true;
        findPaths(maze, i-1, j, n, visited, temp+'U', ans);
        visited[i][j]=false;

        visited[i][j]=true;
        findPaths(maze, i, j+1, n, visited, temp+'R', ans);
        visited[i][j]=false;
    }
    public static void main(String[] args) {
        int n=4;
        int[][] maze={{1,0,0,0},{1,1,0,1},{1,1,0,0},{0,1,1,1}};
        ArrayList<String> ans=new ArrayList<>();
        boolean[][] visited=new boolean[n][n];
        findPaths(maze,0,0,n,visited,"",ans);
        for (String ele:ans) System.out.println(ele);
    }
}
