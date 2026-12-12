class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        int l=0,r=n-1;
        int []res=new int[2];
        while(l<n && r>-1){
            if(numbers[l]+numbers[r]==target)return new int[]{l+1,r+1};
            if(numbers[l]+numbers[r]>target)r--;
            else l++;
        }
        return res;
    }
}