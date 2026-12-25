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
    static boolean solve(TreeNode root,long min,long max){
        if(root==null) return true;
        if(root.val>=max||root.val<=min) return false;
        boolean left=solve(root.left,min,root.val);
        boolean right=solve(root.right,root.val,max);
        if(left==true&&right==true){
            return true;
        }else{
            return false;
        }
    }
    public boolean isValidBST(TreeNode root) {
        Long min=Long.MIN_VALUE;
        Long max=Long.MAX_VALUE;
        boolean ans=solve(root,min,max);
        return ans;
    }
}