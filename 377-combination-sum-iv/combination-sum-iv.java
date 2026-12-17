class Solution {
    public  int find(int []nums,int target,int[][]dp){
        if(target==0)return 1;
        int res=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>target)continue;
            if(dp[i][target-nums[i]]!=-1)res+=dp[i][target-nums[i]];
            else{ dp[i][target-nums[i]]=find(nums,target-nums[i],dp);
            res+=dp[i][target-nums[i]];}
        }
        return res;
    }
    public int combinationSum4(int[] nums, int target) {
        int [][]dp=new int[nums.length][target+1];
        for(int i=0;i<nums.length;i++)Arrays.fill(dp[i],-1);
        int res=0;
        for(int i=0;i<nums.length;i++){
            if(target<nums[i]){dp[i][target]=0;continue;}
            dp[i][target-nums[i]]=find(nums,target-nums[i],dp);
            res+=dp[i][target-nums[i]];
        }
        return res;
    }
}