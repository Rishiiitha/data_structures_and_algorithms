class Solution {
    public boolean check(int mid,int[]nums,int k){
        int sp=1;
        int sum=0;
        for(int num:nums){
            sum+=num;
            if(sum>mid)
            {
                sp++;sum=num;
                }
        }
        return  sp<=k;
    }
    public int splitArray(int[] nums, int k) {
        int l=0;
        int h=0;
        for(int num:nums){
            h+=num;
            l=Math.max(num,l);
        }
        while(l<=h)
        {
            int mid=l+(h-l)/2;
            if(check(mid,nums,k))
            {h=mid-1;}
            else l=mid+1;
        }
        return l;
    }
}