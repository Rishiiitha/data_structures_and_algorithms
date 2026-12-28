class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int []res=new int[spells.length];
        for(int i=0;i<spells.length;i++){
            int l=0,r=potions.length-1;
            while(l<=r){
                int mid=l+(r-l)/2;
                long x=(long)potions[mid]*spells[i];
                if(x>=success)r=mid-1;
                else l=mid+1;
            }
            res[i]=potions.length-r-1;
        }
        return res;
    }
}