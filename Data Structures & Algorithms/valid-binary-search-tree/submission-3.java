class Solution {

    int rootValue;

    public boolean isValidBST(TreeNode root) {
        if(root == null) {
            return true;
        }

        rootValue = root.val;

        return isBinarySearch(root.left, 1, Long.MIN_VALUE, rootValue) &&
               isBinarySearch(root.right, 2, rootValue, Long.MAX_VALUE);
    }

    private boolean isBinarySearch(TreeNode node, int side, long min, long max) {

        if(node == null) {
            return true;
        }

        if(node.val <= min || node.val >= max) {
            return false;
        }

        if(side == 1 && node.val >= rootValue) {
            return false;
        }

        if(side == 2 && node.val <= rootValue) {
            return false;
        }

        return isBinarySearch(node.left, side, min, node.val) &&
               isBinarySearch(node.right, side, node.val, max);
    }
}