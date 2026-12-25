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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode n=null;
        TreeNode r=root;
        if(r==null){
             root=new TreeNode(val);
            return root;
        }
        while(r!=null){
            if(r.val>val){
                n=r;
                r=r.left;
            }else{
                n=r;
                r=r.right;
            }
        }
        if(n.val>val){
            n.left=new TreeNode(val);
        }else{
            n.right=new TreeNode(val);
        }
        return root;
    }
}