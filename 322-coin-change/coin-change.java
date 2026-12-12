class Solution {
    public int find(int amt,int coin,int[]dp){
        if(amt<coin)return Integer.MAX_VALUE-1;
        else return 1+dp[amt-coin];
    }
    public int coinChange(int[] coins, int amount) {
        int []dp=new int[amount+1];
        for(int i=1;i<=amount;i++){
            int min=Integer.MAX_VALUE-1;
            for(int coin:coins)min=Math.min(min,find(i,coin,dp));
            dp[i]=min;
            //System.out.println(dp[i]+" "+i);
        }
        if(dp[amount]==Integer.MAX_VALUE-1)return -1;
        return dp[amount];
    }
}