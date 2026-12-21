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

import java.util.*;
class Solution {
    public int minimumOperations(TreeNode root) {
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int swaps = 0;
        while (!queue.isEmpty()) {
            int width = queue.size();
            long[] order = new long[width];
            for (int i = 0; i < width; i++) {
                TreeNode node = queue.remove();
                order[i] = ((long) node.val << 32) | i;
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            Arrays.sort(order);
            boolean[] seen = new boolean[width];
            for (int i = 0; i < width; i++) {
                if (seen[i]) continue;
                int length = 0;
                for (int j = i; !seen[j]; j = (int) order[j]) {
                    seen[j] = true;
                    length++;
                }
                swaps += length - 1;
            }
        }
        return swaps;
    }
}