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
    public TreeNode traverseTree(int[] preorder, int preStart, int preEnd, int[] inorder, int inStart, int inEnd, HashMap<Integer, Integer> index){
        if(preStart > preEnd || inStart > inEnd)
            return null;
        
        TreeNode root = new TreeNode(preorder[preStart]);

        int mid = index.get(preorder[preStart]);
        int newPreEnd = preStart + (mid - inStart);

        root.left = traverseTree(preorder, preStart+1, newPreEnd, inorder, inStart, mid - 1, index);
        root.right = traverseTree(preorder, newPreEnd + 1, preEnd, inorder,mid + 1, inEnd, index);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> in = new HashMap<>();
        
        for(int i = 0; i<inorder.length; i++)
            in.put(inorder[i], i);

        return traverseTree(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, in);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna