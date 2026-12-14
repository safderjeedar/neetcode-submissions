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
    boolean fun(TreeNode p, TreeNode q){
        if(p==null)
          return q == null;
        if(q==null)
          return p == null;
      return (p.val==q.val) &&  fun(p.left,q.left) && fun(p.right,q.right);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return fun(p,q);
    }
}
