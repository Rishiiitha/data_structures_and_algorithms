class Solution {
    List<List<Integer>>res=new ArrayList<>();
    public void  find(int []nums,int []vis,List<Integer>list){
        //System.out.println(list);
        int n=nums.length;
        if(list.size()==n){res.add(new ArrayList<>(list));return;}
        for(int i=0;i<n;i++){
            if(vis[i]==0){
                vis[i]=1;
                list.add(nums[i]);
                find(nums,vis,list);
                vis[i]=0;
                list.remove(list.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        int []vis=new int[n];
       for(int i=0;i<n;i++){
        vis[i]=1;
        List<Integer>curr=new ArrayList<>();
        curr.add(nums[i]);
        find(nums,vis,curr);
        vis[i]=0;
       } 
       return res;
    }
}