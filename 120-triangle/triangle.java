class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        int [][]dp=new int[n][n];
        int mini=Integer.MAX_VALUE;
        dp[0][0]=triangle.get(0).get(0);
        for(int i=1;i<n;i++){
            dp[i][0]=dp[i-1][0]+triangle.get(i).get(0);
            for(int j=1;j<triangle.get(i).size();j++){
                int m=dp[i-1][j-1];
                if(j!=triangle.get(i).size()-1) m=Math.min(m,dp[i-1][j]);
                dp[i][j]=triangle.get(i).get(j)+m;
                if(i==n-1)mini=Math.min(mini,dp[i][j]);
            }
            if(i==n-1)mini=Math.min(mini,dp[i][0]);
        }
        if(n==1)return dp[0][0];
        return mini;
    }
}