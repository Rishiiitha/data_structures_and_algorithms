/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int maxLevelSum(TreeNode root) {
       Queue<TreeNode>q=new LinkedList<>();
       int res=1;
       long ms=root.val;
       q.offer(root);
       int l=1;
       while(!q.isEmpty()){
        long sum=0,f=0;
        int size=q.size();
        for(int i=0;i<size;i++){
            TreeNode curr=q.poll();
            if(curr.left!=null){sum+=curr.left.val;q.offer(curr.left);f=1;}
            if(curr.right!=null){sum+=curr.right.val;q.offer(curr.right);f=1;}
        }
        l++;
        if(sum>ms && f==1){ms=sum;res=l;}
       } 
       return res;
    }
}