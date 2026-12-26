class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        long sum=0;
        int n=nums.length;
        Queue<Integer>q=new LinkedList<>();
        int res=n+1;
        for(int num:nums){
            q.offer(num);
            sum+=num;
            while(sum-q.peek()>=target)sum-=q.poll();
            if(sum>=target)res=Math.min(res,q.size());
        }
        if(res==n+1)return 0;
        return res;
    }
}