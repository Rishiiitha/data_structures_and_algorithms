class Solution {
    public void dfs(List<List<Integer>>adj,int r,int c,Set<Integer>curr,List<List<Integer>>ans){
        if(curr.contains(c))return;
        if(r!=c)curr.add(c);
        else return;
        if(ans.size()>c){
            for(int val:ans.get(c)){
                curr.add(val);
            }
            return;
        }
        
        for(int i : adj.get(c)){
            dfs(adj,c,i,curr,ans);
        }
        return;
    }
    public List<List<Integer>> getAncestors(int n, int[][] e) {
        List<List<Integer>>ans=new ArrayList<>();
        List<List<Integer>>adj=new ArrayList<>();
        int [][]edges=new int[n][n];
        for(int i=0;i<n;i++)adj.add(new ArrayList<Integer>());
        for(int []p:e){
            adj.get(p[1]).add(p[0]);
            edges[p[1]][p[0]]=1;
        }
        for(int i=0;i<n;i++){
            Set<Integer>set=new HashSet<>();
            int []visited=new int[n];
            for(int j : adj.get(i)){
                dfs(adj,i,j,set,ans);
            }
            List<Integer>ls=new ArrayList<>(set);
            Collections.sort(ls);
            ans.add(ls);
        }
        return ans;
    }
}