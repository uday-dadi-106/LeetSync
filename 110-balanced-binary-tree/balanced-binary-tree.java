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
   /* static int hight(TreeNode root){
        if(root==null){
            return 0;
        }
        int l=hight(root.left);
        int r=hight(root.right);
        return 1+Math.max(l,r);
    }*/
    static int check(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=check(root.left);
        if(left==-1){
            return -1;
        }
        int right=check(root.right);
        if(right==-1){
            return -1;
        }
        if(Math.abs(left-right)>1){
           return -1;
        }
        return Math.max(left,right)+1;
    }
    public boolean isBalanced(TreeNode root) {
       if(check(root)==-1){
        return false;
       }
       return true;
      /* if(root==null){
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
       return true;*/
    }
}