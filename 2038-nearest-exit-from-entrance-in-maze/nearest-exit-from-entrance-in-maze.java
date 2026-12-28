class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int steps=0;
        Queue<int[]>q=new LinkedList<>();
        int[]dr=new int[]{1,0,-1,0};
        int []dc=new int[]{0,1,0,-1};
        if(maze[entrance[0]][entrance[1]]=='+')return -1;
        q.offer(entrance);
        int n=maze.length;
        int m=maze[0].length;
        while(!q.isEmpty()){
            int size=q.size();
            for(int j=0;j<size;j++){
                int []curr=q.poll();
                int r=curr[0];
                int c=curr[1];
                if(maze[r][c]=='+')continue;
                maze[r][c]='+';
                for(int i=0;i<4;i++){
                    int nr=r+dr[i];
                    int nc=c+dc[i];
                    if(nr<0 || nc<0 || nr==n || nc==m ||maze[nr][nc]=='+')continue;
                    if(nr==0 || nc== 0 || nr==n-1 || nc==m-1)return steps+1;
                    q.offer(new int[]{nr,nc});
                }
            }
            steps++;
        }
        return -1;
    }
}