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

class Pairs {
    TreeNode root;
    int level;
    Pairs(TreeNode root, int level) {
        this.root = root;
        this.level = level;
    }
}

class Solution {
    public int minimumOperations(TreeNode root) {
        if (root == null) return 0;
        int ans = 0;
        
        Queue<Pairs> q = new LinkedList<>();
        q.add(new Pairs(root, 0));
 
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                Pairs front = q.remove();
                TreeNode node = front.root;
                int level = front.level;
                
                currentLevel.add(node.val);

                if (node.left != null) q.add(new Pairs(node.left, level + 1));
                if (node.right != null) q.add(new Pairs(node.right, level + 1));
            }

            ans += minSwaps(currentLevel);
        }
        
        return ans;
    }

    private int minSwaps(List<Integer> arr) {
        int n = arr.size();
        int swaps = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr.get(i), i);
        }

        List<Integer> sorted = new ArrayList<>(arr);
        Collections.sort(sorted);

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i] || arr.get(i).equals(sorted.get(i))) continue;

            int cycleSize = 0;
            int j = i;

            while (!visited[j]) {
                visited[j] = true;
                j = map.get(sorted.get(j));
                cycleSize++;
            }

            if (cycleSize > 0) swaps += (cycleSize - 1);
        }

        return swaps;
    }
}