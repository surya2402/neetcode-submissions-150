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
    PriorityQueue<Integer> pq;
    public int kthSmallest(TreeNode root, int k) {
        pq=new PriorityQueue<>();
        addValue(root);
        int ans=-1;
        while(k>0){
            ans=pq.poll();
            k--;
        }
        return ans;
        
    }
    private void addValue(TreeNode node){
        if(node==null){
            return ;
        }
        pq.offer(node.val);
        addValue(node.left);
        addValue(node.right);
        return ;
    }
    //this takes O(nlogn + nlogk)
}
