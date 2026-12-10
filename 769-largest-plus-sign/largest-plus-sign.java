class Solution {
    public int up(int[][]dp,int i,int j){
        if(i<0||dp[i][j]==-1 )return 0;
        return 1+up(dp,i-1,j);
    }
    public int down(int[][]dp,int i,int j){
        if( i==dp.length || dp[i][j]==-1)return 0;
        return 1+down(dp,i+1,j);
    }
    public int left(int[][]dp,int i,int j){
        if(dp[i][j]==-1)return 0;
        return dp[i][j];
    }
    public int right(int[][]dp,int i,int j){
        if(j==dp.length|| dp[i][j]==-1 )return 0;
        return 1+right(dp,i,j+1);
    }
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        int [][]dp=new int[n][n];
        for(int []m:mines){
            dp[m[0]][m[1]]=-1;
        }
        for(int i=0;i<n;i++){
            if(dp[i][0]!=-1)dp[i][0]=1;
            for(int j=1;j<n;j++){
                if(dp[i][j]==-1)continue;
                if(dp[i][j-1]!=-1)dp[i][j]=dp[i][j-1]+1;
                else dp[i][j]=1;
            }
        }
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(dp[i][j]==-1)continue;
                int m1=Math.min(up(dp,i,j),down(dp,i,j));
                int m2=Math.min(left(dp,i,j),right(dp,i,j));
                ans=Math.max(ans,Math.min(m1,m2));
            }
        }
        return ans;
    }
}