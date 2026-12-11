class Pair{
    int node,w;
    public  Pair(int node,int w){
        this.node=node;this.w=w;
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int []dis=new int [n+1];
        Arrays.fill(dis,Integer.MAX_VALUE);
        int []visited=new int[n+1];
        dis[k]=0;
        dis[0]=0;
        List<List<Pair>>adj=new ArrayList<>();
        for(int i=0;i<=n;i++)adj.add(new ArrayList<Pair>());
        for(int []t:times){
            adj.get(t[0]).add(new Pair(t[1],t[2]));
        }
        Queue<Integer>q=new LinkedList<>();
        q.offer(k);   
        while(!q.isEmpty()){
            int curr=q.poll();
            for(Pair nei:adj.get(curr)){
                if(dis[nei.node]>dis[curr]+nei.w){
                dis[nei.node]=Math.min(dis[curr]+nei.w,dis[nei.node]);
                q.offer(nei.node);}
            }
        }
        int res=-1;
        for(int i=0;i<=n;i++){if(dis[i]==Integer.MAX_VALUE)return -1;res=Math.max(res,dis[i]);}
        return res;
    }
}