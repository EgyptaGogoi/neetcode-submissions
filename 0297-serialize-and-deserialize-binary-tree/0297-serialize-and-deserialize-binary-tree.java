/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
     private static final int NULL = -2000;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) return "";
        StringBuilder ans = new StringBuilder();
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            if(node.val == NULL){
                ans.append("null").append(",");
                continue;
            }
            ans.append(node.val);
            if(node.left == null)
                queue.offer(new TreeNode(NULL));
            else
                queue.offer(node.left);
            if(node.right == null)
                queue.offer(new TreeNode(NULL));
            else
                queue.offer(node.right);
            ans.append(",");
        }
        ans.setLength(ans.length() - 1);
        return ans.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) 
            return null;
        String[] tree = data.split(",");

        Queue<TreeNode> queue = new ArrayDeque<>();

        int i = 1;
        int n = tree.length;
        
        TreeNode root = new TreeNode(Integer.parseInt(tree[0]));
        queue.offer(root);

        while(!queue.isEmpty() && i< n){
            TreeNode curr = queue.poll();

            String s1 = tree[i++];
            if(!s1.equals("null")){
                curr.left = new TreeNode(Integer.parseInt(s1));
                queue.offer(curr.left);
            }

            if(i < n){
                String s2 = tree[i++];
                if(!s2.equals("null")){
                    curr.right = new TreeNode(Integer.parseInt(s2));
                    queue.offer(curr.right);
                }
            }
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna