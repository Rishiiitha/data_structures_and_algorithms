class Solution {
    List<List<Integer>>res=new ArrayList<>();
    public void find(int target,List<Integer>curr,int prev,int []cnt){
        //System.out.println(curr+" "+target);
        if(target==0){res.add(new ArrayList<>(curr));return;}
        if(target<0)return;
        for(int i=prev;i<=50;i++){
            if(i>target || cnt[i]<1)continue;
            cnt[i]--;
            curr.add(i);
            find(target-i,curr,i,cnt);
            cnt[i]++;
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int []cnt=new int[50+1];
        for(int num:candidates)cnt[num]++;
        for(int i=1;i<=50;i++){
            if(cnt[i]<1)continue;
            List<Integer>curr=new ArrayList<Integer>();
            curr.add(i);
            cnt[i]--;
            find(target-i,curr,i,cnt);
        }
        return res;
    }
}