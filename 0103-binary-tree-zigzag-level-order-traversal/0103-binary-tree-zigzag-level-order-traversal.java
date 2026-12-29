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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
       List<List<Integer>>zigzag=new ArrayList<>(); 
       if(root==null){
        return zigzag;
       }
       boolean flag=false;
       Queue<TreeNode>q=new LinkedList<>();
       q.add(root);
       
       while(!q.isEmpty()){
        int n=q.size();
        List<Integer>level=new ArrayList<>();
        Stack<Integer>reverse=new Stack<>();
        for(int i=0;i<n;i++){
           TreeNode curr=q.remove();
           if(flag){
            reverse.add(curr.val);
           }else{
            level.add(curr.val);
           }
           if(curr.left!=null){
            q.add(curr.left);
           }
           if(curr.right!=null){
            q.add(curr.right);
           }
        }
        flag=!flag;
        
        while(!reverse.isEmpty()){
            level.add(reverse.pop());
        }
        zigzag.add(level);
       }
    
       return zigzag;
    
    }
}