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
    public int findSecondMinimumValue(TreeNode root) {
        if(root==null){
            return -1;
        }
        Queue<TreeNode>q=new LinkedList<>();
        int min=root.val;
        long smin=Long.MAX_VALUE;
        q.add(root);
        while(!q.isEmpty()){
            TreeNode curr=q.remove();
            if(curr.val<smin && curr.val>min){
                smin=curr.val;
            }
            if(curr.val<smin){
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
        }
        return smin!=Long.MAX_VALUE? (int)smin:-1;
    }
}