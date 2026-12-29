class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(b[1],a[1]));
        int[]prev=intervals[0];
        int res=0,n=intervals.length;
        for(int i=0;i<n;i++){
            int f=0;
            for(int j=0;j<n;j++){
                if(i==j)continue;
                if(intervals[i][0]>=intervals[j][0] && intervals[i][1]<=intervals[j][1]){f=1;break;}
            }
            if(f==0)res++;
        }
        return res;
    }
}