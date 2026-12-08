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
    public int[] f(TreeNode root){
        if(root == null) return new int[]{0,0};

        int[] l = f(root.left);
        int[] r = f(root.right);
        int max = Math.max(root.val, Math.max(l[1], r[1]));
        int res = l[0]+r[0]+(max == root.val?1:0);
        return new int[]{res, max};
    }
    public int countDominantNodes(TreeNode root) {
        return f(root)[0];
    }
}