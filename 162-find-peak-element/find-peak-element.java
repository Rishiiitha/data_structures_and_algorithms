class Solution {
    public int findPeakElement(int[] nums) {
        int l=0;
        int r=nums.length-1;
        if(nums.length==1)return 0; 
        while(l<=r){
            int mid=l+(r-l)/2;
            int a=0,b=0;
            if(mid==0)a=Integer.MIN_VALUE;
            else a=nums[mid-1];
            if(mid==nums.length-1)b=Integer.MIN_VALUE;
            else b=nums[mid+1];
            if(nums[mid]>a && nums[mid]>b)return mid;
            if(a>b)r=mid-1;
            else l=mid+1;
        }
        return l;
    }
}