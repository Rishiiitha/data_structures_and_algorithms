class Solution {
    public int check(int[][]dp, int i,int j){
        int ans=0;
        int minWidth = Integer.MAX_VALUE;
        for(int k=i;k>i-dp[i][j] && k>-1;k--){
            if(dp[k][j]==0)break;
            minWidth = Math.min(minWidth, dp[k][j]);
            int side = Math.min(minWidth, i - k + 1);
            ans = Math.max(ans, side * side);
        }
        return ans;
    }
    public int maximalSquare(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int [][]dp=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]=='0')continue;
                if(j==0)dp[i][j]=matrix[i][j]-'0';
                else dp[i][j]=dp[i][j-1]+1;
            }
        }
        int res=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                res=Math.max(res, check(dp,i,j));
                System.out.println(res);
            }
        }
        return res;
    }
}