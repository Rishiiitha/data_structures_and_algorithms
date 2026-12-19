class Solution {
    int count=0;
    public void find(TreeNode root, long target){
        if(root==null)return;
        if(target-root.val==0)count++;
        find(root.left,target-root.val);
        find(root.right,target-root.val);
    }
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null)return count;
        if(root.left!=null)pathSum(root.left,targetSum);
        if(root.right!=null)pathSum(root.right,targetSum);
        find(root,targetSum);
        return count;
    }
}