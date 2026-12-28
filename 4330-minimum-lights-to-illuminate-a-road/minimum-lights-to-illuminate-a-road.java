class Solution {
    public void make(int []vis,int []lights,int i){
        int n=vis.length;
        if(i==0){vis[i]=lights[i];return;}
        if(lights[i]<vis[i-1])vis[i]=vis[i-1]-1;
        else {
            vis[i]=lights[i];
        }
    }
    public void right(int []vis,int []lights,int i){
        int n=vis.length;
        if(i==n-1)vis[i]=Math.max(vis[i],lights[i]);
        else vis[i]=Math.max(vis[i],vis[i+1]-1);
        return;
    }
    public int minLights(int[] lights) {
        int n=lights.length;
        int []vis=new int [n];
        for(int i=0;i<n;i++){
            make(vis,lights,i);

        }
        for(int i=n-1;i>=0;i--){
            right(vis,lights,i);

        }
        //for(int i=0;i<n;i++)System.out.print(vis[i]+" ");
        int j=0;int c=0;
        while(j<n){
            if(vis[j]==0){
                if(j<n-1 && vis[j+1]==1);
                else if(j>0 && vis[j-1]==1);
                else {c++;j+=2;}
            }
            j++;
        }
        return c;
    }
}