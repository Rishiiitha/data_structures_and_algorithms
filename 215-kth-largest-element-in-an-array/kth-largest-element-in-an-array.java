class Solution {
    public int findKthLargest(int[] nums, int k) {
        Queue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:nums)pq.offer(num);
        while(--k>0)pq.poll();
        return pq.poll();
    }
}