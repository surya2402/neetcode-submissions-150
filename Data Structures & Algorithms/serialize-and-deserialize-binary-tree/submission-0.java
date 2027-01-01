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

public class Codec {
    
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        buildPreorder(root,sb);

        return sb.toString();
    }
    private void buildPreorder(TreeNode root,StringBuilder sb){
        if(root==null){
            sb.append("null,");
            return ;
        }
        sb.append(root.val).append(",");
        buildPreorder(root.left,sb);
        buildPreorder(root.right,sb);
        return ;
    }
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<String> queue=new LinkedList<>(Arrays.asList(data.split(",")));
        
        return buildTree(queue);

    }
    private TreeNode buildTree(Queue<String> q){
        String value=q.poll();
        if(value.equals("null")){
            return null;
        }
        TreeNode root=new TreeNode(Integer.parseInt(value));
        root.left=buildTree(q);
        root.right=buildTree(q);
        return root;
    }
}
