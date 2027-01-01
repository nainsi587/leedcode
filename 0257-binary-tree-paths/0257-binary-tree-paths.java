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
    public List<String> binaryTreePaths(TreeNode root) {
       List<String>list=new ArrayList<>();
       path(root,"",list);
       return list;

    }
    public static void path(TreeNode node ,String str,List<String>list){
        if(node==null){
            return;
        }
        if(str.isEmpty()){
            str+=node.val;
        }else{
            str+="->"+node.val;
        }
        if(node.left==null && node.right==null){
            list.add(str);
        }
        path(node.left,str,list);
        path(node.right,str,list);
    }

       
}