class Solution {
    
    public int nthUglyNumber(int n) {
        long []dp=new long[n+1];
        Queue<Long>pq=new PriorityQueue<>();
        pq.offer(1l);
        Set<Long>set=new HashSet<>();
        for(int i=1;i<n;i++){
           while(set.contains(pq.peek()))pq.poll();
           dp[i]=pq.poll();
           set.add(dp[i]);
           pq.add(dp[i]*2);
           pq.add(dp[i]*3);
           pq.add(dp[i]*5);
        }
        while(set.contains(pq.peek()))pq.poll();
        long res=pq.poll();
        return (int)res;
    }
}