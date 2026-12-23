
class Solution {
    int res=0;
    HashMap<TreeNode,int []>hm=new HashMap<>();
    public int find(TreeNode root,int dir){
        if(root==null)return 0;
        if(hm.containsKey(root)){
            if(dir==0)return 1+hm.get(root)[1];
            else return 1+hm.get(root)[0];
        }
        hm.put(root,new int[]{find(root.left,0),find(root.right,1)});
        res=Math.max(res,Math.max(hm.get(root)[0],hm.get(root)[1]));
        if(dir==0)return 1+hm.get(root)[1];
        else return 1+hm.get(root)[0];
    }
    public int longestZigZag(TreeNode root) {
        if(root==null)return 0;
        hm.put(root,new int[]{find(root.left,0),find(root.right,1)});
        res=Math.max(res,Math.max(hm.get(root)[0],hm.get(root)[1]));
        return res;
    }
}