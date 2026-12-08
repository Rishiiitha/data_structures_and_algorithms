class Solution {
    public void check(int[][]grid,int i,int j ,int[][]dp){
        int n=grid.length;
        if(i==n-1){dp[i][j]=grid[i][j];return ;}
        int max=Integer.MAX_VALUE;
        if(dp[i][j]!=max)return;
        for(int k=0;k<n;k++){
            if(k==j)continue;
            check(grid,i+1,k,dp);
            dp[i][j]=Math.min(grid[i][j]+dp[i+1][k],dp[i][j]);
        }
    }
    public int minFallingPathSum(int[][] grid) {
        int chosen =-1;
        int min=Integer.MAX_VALUE;
        int n=grid.length;
        int[][]dp=new int[n][n];
        for(int i=0;i<n;i++)Arrays.fill(dp[i],Integer.MAX_VALUE);
        for(int i=0;i<n;i++){
            check(grid,0,i,dp);
            min=Math.min(dp[0][i],min);
        }
        return min;
    }
}