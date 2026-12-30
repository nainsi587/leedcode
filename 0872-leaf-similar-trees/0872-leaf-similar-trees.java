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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer>list1=new ArrayList<>();
        List<Integer>list2=new ArrayList<>();
        leaf(root1,list1);
        leaf(root2,list2);
        if(list1.equals(list2)){
            return true;
        }else{
            return false;
        }
       
        
        
    }
    public List<Integer> leaf(TreeNode node,List<Integer>ans){
        
        if(node==null){
            return ans;
        }
       
        if(node.left==null && node.right==null){
            ans.add(node.val);
        }
        leaf(node.left,ans);
        leaf(node.right,ans);
        return ans;
    }
}