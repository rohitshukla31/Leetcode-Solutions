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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        levels(root, ans);
        return ans;
    }

    public static void levels(TreeNode root, List<Integer> ans){
        if(root == null) return;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        TreeNode prev = null;
        
        while(q.size()>0){
            
            TreeNode curr = q.remove();
            if(curr == null){
                ans.add(prev.val);
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                prev = curr;
                if(prev.left != null){
                    q.add(prev.left);
                }
                if(prev.right != null){
                    q.add(prev.right);
                }
            }
            
        }

    }


}