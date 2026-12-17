class Solution {
    List<List<Integer>>res=new ArrayList<>();
    public void find(int []candidates,int target,List<Integer>curr,int prev){
        //System.out.println(curr + " "+target);
        if(target==0){res.add(new ArrayList<>(curr));return;}
        if(target<0)return;
        for(int i=prev;i<candidates.length;i++){
            int num=candidates[i];
            if(num>target)continue;
            curr.add(num);
            find(candidates,target-num,curr,i);
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        for(int i=0;i<candidates.length;i++){
            int num=candidates[i];
            List<Integer>curr=new ArrayList<Integer>();
            curr.add(num);
            find(candidates,target-num,curr,i);
        }
        return res;
    }
}