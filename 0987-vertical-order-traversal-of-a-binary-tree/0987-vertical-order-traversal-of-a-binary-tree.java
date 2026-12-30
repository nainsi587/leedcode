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
    class pair{
        int col;
        int row;
        TreeNode node;
        pair(TreeNode node,int row,int col){
            this.node=node;
            this.col=col;
            this.row=row;
        }
    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<pair>q=new LinkedList<>();
        List<int[]>list=new ArrayList<>();
        q.add(new pair(root,0,0));
        while(!q.isEmpty()){
          pair curr=q.remove();
          list.add(new int[]{curr.col,curr.row,curr.node.val});
          if(curr.node.left!=null){
            q.add(new pair(curr.node.left,curr.row+1,curr.col-1));
          }
           if(curr.node.right!=null){
            q.add(new pair(curr.node.right,curr.row+1,curr.col+1));
          }

        }
        Collections.sort(list,(a,b)->{
            if(a[0]!=b[0]){
                return a[0]-b[0];
            }
            if(a[1]!=b[1]){
                return a[1]-b[1];
            }
            return a[2]-b[2];
        });
        int prevcol=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++){
            int node[]=list.get(i);
            if(node[0]!=prevcol){
                ans.add(new ArrayList<>());
                prevcol=node[0];
            }
            ans.get(ans.size()-1).add(node[2]);
        }
        return ans;
    }
}