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

    public int pathSum(TreeNode root, int targetSum) {
        if(root == null) {
            return 0;
        }

        return findsum(root, targetSum, 0)
             + pathSum(root.left, targetSum)
             + pathSum(root.right, targetSum);
    }

    int findsum(TreeNode root, int targetSum, long currsum) {
        if(root == null) {
            return 0;
        }

        currsum += root.val;

        int count = 0;

        if(currsum == targetSum) {
            count++;
        }

        count += findsum(root.left, targetSum, currsum);
        count += findsum(root.right, targetSum, currsum);

        return count;
    }
}