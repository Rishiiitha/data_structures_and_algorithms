class Solution {
    int xtra=0;
    public void dfs(List<List<Integer>>adj,int node,int []vis){
        vis[node]=1;
        for(int nei:adj.get(node)){if(vis[nei]==0)dfs(adj,nei,vis);else xtra++;}
        return;
    }
    public int makeConnected(int n, int[][] connections) {
        int []vis=new int[n];
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++)adj.add(new ArrayList<>());
        for(int []c:connections){
            adj.get(c[0]).add(c[1]);
            adj.get(c[1]).add(c[0]);
        }
        int c=0;
        for(int i=0;i<n;i++){
            if(vis[i]==0){
                dfs(adj,i,vis);
                c++;
            }
        }
        xtra-=connections.length;
        if(xtra<c-1)return -1;
        return c-1;
    }
}