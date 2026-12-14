class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n=nums.length;
        int first,second=Integer.MAX_VALUE;
        first=nums[0];
        for(int i=1;i<n;i++){
            if(nums[i]<first && nums[i]<second)first=nums[i];
            else if(nums[i]>second)return true;
            else if(nums[i]>first && nums[i]<second)second=nums[i];
        }
        return false;
    }
}