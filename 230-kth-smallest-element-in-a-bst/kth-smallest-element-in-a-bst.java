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
    static void inorder(TreeNode root,ArrayList list){
      if(root==null){
        return;
      }
      inorder(root.left,list);
      list.add(root.val);
      inorder(root.right,list);

    }
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> list=new ArrayList<Integer>();
        inorder(root,list);
        Collections.sort(list);
        return list.get(k-1);

    }
}