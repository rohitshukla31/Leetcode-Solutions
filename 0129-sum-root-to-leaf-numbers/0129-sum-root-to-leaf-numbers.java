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
    public int sumNumbers(TreeNode root) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        dfs(root, new ArrayList<>(), ans);
        int sum = 0;
        for(int i=0; i<ans.size(); i++){
            int curr = 0;
            for(int j=0; j<ans.get(i).size(); j++){
                curr = curr*10 + ans.get(i).get(j);
            }

            sum += curr;
        }
        return sum;

    }

    public void dfs(TreeNode root, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> ans){
        if(root == null) return;

        list.add(root.val);
        if(root.left == null && root.right == null){
            ans.add(new ArrayList<>(list));
        }

        dfs(root.left, list, ans);
        dfs(root.right, list,  ans);
        list.remove(list.size()-1);

    }

    
}