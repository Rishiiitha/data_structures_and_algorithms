class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int x=0,y=0;
        int dx=1,dy=0;
        int n=matrix.length;
        int m=matrix[0].length;
        List<Integer>res=new ArrayList<>();
        int k=0;
        for(int i=0;i<n*m;i++){
            res.add(matrix[y][x]);
            matrix[y][x]=-101;
            if(x+dx>=m || y+dy>=n || x+dx<0 || y+dy<0 || matrix[y+dy][x+dx]==-101){
                int temp=dx;
                dx=-dy;
                dy=temp;
            }
            x+=dx;
            y+=dy;
        }
        return res;
    }
}