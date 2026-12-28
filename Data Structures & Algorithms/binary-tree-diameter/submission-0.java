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
    int max;
    public int diameterOfBinaryTree(TreeNode root) {
       max=Integer.MIN_VALUE;
       if(root==null){
        return 0;
       }
       TreeNode node=root;
       int lh=findMax(node.left);
       int rh=findMax(node.right);
       return Math.max(lh+rh,max);
    }
    private int findMax(TreeNode node){
        
       if(node==null){
        return 0;
       }
       
       int lh=findMax(node.left);
       int rh=findMax(node.right);
       max=Math.max(lh+rh,max);
       return Math.max(lh,rh)+1;
    }
}
