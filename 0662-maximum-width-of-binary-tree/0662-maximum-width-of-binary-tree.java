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
    public class pair{
        TreeNode node;
        int idx;
        pair(TreeNode node,int idx){
            this.node=node;
            this.idx=idx;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }
        Queue<pair>q=new LinkedList<>();
        q.add(new pair(root,0));
        int mwidth=0;
        while(!q.isEmpty()){
            int n=q.size();
            int min=q.peek().idx;
            int first=0;
            int last=0;
            
            for(int i=0;i<n;i++){
              pair curr=q.remove();
              int idx=curr.idx-min;
              if(i==0){
                first=idx;

              }
              if(i==n-1){
                last=idx;
              }
            
              if(curr.node.left!=null){
                q.add(new pair(curr.node.left,2*idx+1));
              }
              if(curr.node.right!=null){
                q.add(new pair(curr.node.right,2*idx+2));
              }
            }
            mwidth=Math.max(mwidth,last-first+1);
        }
        return mwidth;
       

        
    }
}