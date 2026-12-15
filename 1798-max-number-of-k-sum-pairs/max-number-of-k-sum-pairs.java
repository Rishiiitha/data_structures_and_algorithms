class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int l=0,r=n-1,op=0;
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int num:nums)hm.put(num,hm.getOrDefault(num,0)+1);
        for(int key:hm.keySet()){
            if(k-key==key)op+=Math.floor(hm.get(key)/2);
            else if(hm.containsKey(k-key)){
                op+=Math.min(hm.get(key),hm.get(k-key));
                hm.put(key,0);
                hm.put(k-key,0);
            }
        }
        return op;
    }
}