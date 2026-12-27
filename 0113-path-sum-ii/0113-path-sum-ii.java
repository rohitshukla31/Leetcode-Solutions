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

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Sum(root, targetSum, list, ans);
        return ans;
    }

    public void Sum(TreeNode root, int target, List<Integer> list, List<List<Integer>> ans) {
        if (root == null)
            return;

        list.add(root.val);
        if (root.left == null && root.right == null) {
            if (root.val == target) {
                ans.add(new ArrayList(list));
            }

        }

        else {

            Sum(root.left, target - root.val, list, ans);
            Sum(root.right, target - root.val, list, ans);
        }
        list.remove(list.size() - 1);
    }
}