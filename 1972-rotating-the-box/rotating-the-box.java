class Solution {
    public char[][] rotateTheBox(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        for(int i=0;i<n;i++){
            int dropPos=m-1;
            for(int j=m-1;j>-1;j--){
                while(dropPos>0 && grid[i][dropPos]!='.'){dropPos--;}
                if(grid[i][j]=='*')dropPos=j-1;
                if(dropPos>0 && j<dropPos && grid[i][j]=='#' && grid[i][dropPos]=='.'){
                    grid[i][j]='.';
                    grid[i][dropPos]='#';
                }
                
            }
        }
        char [][]res=new char [m][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                res[j][n-i-1]=grid[i][j];
            }
        }
        return res;
    }
}