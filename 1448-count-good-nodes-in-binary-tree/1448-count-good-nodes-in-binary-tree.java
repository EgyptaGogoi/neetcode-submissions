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
    int count = 0;
    public void getMaxOnPath(TreeNode root, int max){
        if(root == null)
            return ;
        if(max < root.val)
            max = root.val;
        if(max <= root.val)
            count++;
        getMaxOnPath(root.left, max);
        getMaxOnPath(root.right, max);
    }
    public int goodNodes(TreeNode root) {
        getMaxOnPath(root, Integer.MIN_VALUE);
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna