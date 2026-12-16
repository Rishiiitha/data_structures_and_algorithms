class Solution {
    public int equalPairs(int[][] grid) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int n=grid.length,res=0;
        for(int i=0;i<n;i++){
            int val=0;
            for(int j=0;j<n;j++){
                val+=(j+1)*(grid[i][j]);
            }
            hm.put(i,val);
        }
        for(int j=0;j<n;j++){
            int val=0;
            for(int i=0;i<n;i++){
                val+=(i+1)*(grid[i][j]);
            }
            for(int key:hm.keySet()){
                if(hm.get(key)==val){
                    int f=0;
                    for(int k=0;k<n;k++)if(grid[k][j]!=grid[key][k]){f=1;break;}
                    if(f==0)res++;
                }
            }
        }
        return res;
    }
}