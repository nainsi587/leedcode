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
    static int maxsum=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        maxsum=Integer.MIN_VALUE;
        sum(root);
        return maxsum;
        
    }
    public static int sum(TreeNode root){
        if(root==null ){
            return 0;
        }
        
        int leftsum=Math.max(0,sum(root.left));
        int rightsum=Math.max(0,sum(root.right));
        int currsum=leftsum+rightsum+root.val;
        maxsum=Math.max(currsum,maxsum);
        return root.val+Math.max(leftsum,rightsum);
    }
}