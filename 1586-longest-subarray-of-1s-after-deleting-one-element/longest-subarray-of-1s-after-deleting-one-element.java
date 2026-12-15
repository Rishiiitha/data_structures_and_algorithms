class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int prev=-1;
        int l=0,r=0,res=0,skip=0;
        while(r<n){
            if(nums[r]==0){
                skip++;
                if(skip>1)l=prev+1;
                prev=r;
                skip=1;
            }
            int ans=r-l+1-skip;
            if(skip==0)ans--;
            res=Math.max(ans,res);
            r++;
        }
        return res;
    }
}