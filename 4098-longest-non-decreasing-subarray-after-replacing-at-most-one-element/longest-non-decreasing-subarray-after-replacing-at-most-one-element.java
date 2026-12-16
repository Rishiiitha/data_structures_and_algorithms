class Solution {
    public int longestSubarray(int[] nums) {
        int res=0,n=nums.length;
        int []pre=new int[n];
        int []suf=new int[n];
        for(int i=1;i<n;i++){
            if(nums[i-1]<=nums[i])pre[i]=pre[i-1]+1;
            
        }
        for(int i=n-2;i>-1;i--)if(nums[i+1]>=nums[i])suf[i]=suf[i+1]+1;
        for(int i=0;i<n;i++){
            res=Math.max(pre[i]+1,res);
            res=Math.max(res,suf[i]+1);
            if(i>0)res=Math.max(res,pre[i-1]+2);
            if(i<n-1)res=Math.max(res,suf[i+1]+2);
            if(i<n-1 && i>0 && nums[i-1]<=nums[i+1])res=Math.max(res,pre[i-1]+1+suf[i+1]+1+1);
            res=Math.max(res,suf[i]+pre[i]+1);
            //System.out.println(i+" "+res);
        }
        return res;
    }
}