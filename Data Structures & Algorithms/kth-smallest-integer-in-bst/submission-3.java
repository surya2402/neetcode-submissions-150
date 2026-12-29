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
    int ans=-1;
    int count=0;
    int k;
    public int kthSmallest(TreeNode root, int k) {
       this.k=k;
        inOrder(root);
        return ans;
    }
    private void inOrder(TreeNode node){
        if(node==null || count>=k){
            return ;
        }
        if(node.left!=null){
            inOrder(node.left);
            
        }
        count++;
        
        
        if(count==k){
            ans=node.val;
            return ;
        }
        if(node.right!=null){
            inOrder(node.right);
        }
        return ;
    }
    
}
