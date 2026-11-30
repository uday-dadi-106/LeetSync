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
    static int hight(TreeNode root){
        if(root==null){
            return 0;
        }
        int l=hight(root.left);
        int r=hight(root.right);
        return 1+Math.max(l,r);
    }
    public boolean isBalanced(TreeNode root) {
       if(root==null){
        return true;
       }
       int l=hight(root.left);
       int r=hight(root.right);
       if(Math.abs(l-r)>1){
        return false;
       }
       boolean left=isBalanced(root.left);
       boolean right=isBalanced(root.right);
       if(left==false||right==false){
        return false;
       }
       return true;
    }
}