class Solution {

    class Pair {
        TreeNode node;
        int value;

        Pair(TreeNode node, int value) {
            this.node = node;
            this.value = value;
        }
    }

    public int goodNodes(TreeNode root) {

        if(root == null) {
            return 0;
        }

        int ans = 0;

        Queue<Pair> q = new LinkedList<>();

        q.offer(new Pair(root, Integer.MIN_VALUE));

        while(!q.isEmpty()) {

            int size = q.size();

            for(int i = 0; i < size; i++) {

                Pair pair = q.poll();

                TreeNode curr = pair.node;
                int max = pair.value;

                if(max <= curr.val) {
                    ans++;
                    max = curr.val;
                }

                if(curr.left != null) {
                    q.offer(new Pair(curr.left, max));
                }

                if(curr.right != null) {
                    q.offer(new Pair(curr.right, max));
                }
            }
        }

        return ans;
    }
}