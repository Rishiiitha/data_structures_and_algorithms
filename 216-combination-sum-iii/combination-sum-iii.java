class Solution {
    List<List<Integer>>res=new ArrayList<>();
    public void find(int k,int target,List<Integer>curr,int prev){
        if(target==0 && k==0){res.add(new ArrayList<>(curr));return;}
        if(target<0 || k==0)return;
        for(int i=prev+1;i<10;i++){
            if(i>target)continue;
            curr.add(i);
            find(k-1,target-i,curr,i);
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        for(int i=1;i<10;i++){
            if(i>n)continue;
            List<Integer>curr=new ArrayList<Integer>();
            curr.add(i);
            find(k-1,n-i,curr,i);
        }
        return res;
    }
}