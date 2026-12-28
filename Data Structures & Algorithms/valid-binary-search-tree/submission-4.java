class Solution {


    public boolean isValidBST(TreeNode root) {
        if(root == null) {
            return true;
        }

 

        return isBinarySearch(root,Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isBinarySearch(TreeNode node, long min, long max) {

        if(node == null) {
            return true;
        }

        if(node.val <= min || node.val >= max) {
            return false;
        }

       

        return isBinarySearch(node.left, min, node.val) &&
               isBinarySearch(node.right, node.val, max);
    }
}