class Solution {
    public boolean dfs(List<List<Integer>>adj,int node, int[]visited){
        if(visited[node]==1)return false;
        if(visited[node]==2)return true;
        visited[node]=1;
        for(int nei: adj.get(node)){
            if(dfs(adj,nei,visited)==false)return false;
        }
        visited[node]=2;
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int []visited=new int[numCourses];
        List<List<Integer>>adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++)adj.add(new ArrayList<>());
        for(int []edge:prerequisites){
            adj.get(edge[0]).add(edge[1]);
        }
        for(int i=0;i<numCourses;i++){
            if(visited[i]==0 && dfs(adj,i,visited)==false)return false;
        }
        return true;
    }
}