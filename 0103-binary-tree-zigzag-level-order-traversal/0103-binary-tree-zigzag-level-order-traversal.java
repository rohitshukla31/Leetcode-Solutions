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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Levels(root,list, ans);
        for(int i=0; i<ans.size(); i++){
            if(i%2 != 0){
                Collections.reverse(ans.get(i));
            }
        }

        return ans;
    }

    public static void Levels(TreeNode root, List<Integer> list, List<List<Integer>> ans){

        if(root == null) return;
        Queue<TreeNode> q = new LinkedList<>();
        
        q.add(root);
        q.add(null);
        while(q.size()>0){
            TreeNode curr = q.remove();
            if(curr == null){
                // if(ans.size()%2 != 0){
                //     Collections.reverse(list);
                // }
                ans.add(new ArrayList(list));
                list.clear();
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                list.add(curr.val);
                if(curr.left!= null){
                    q.add(curr.left);
                }
                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }
    }
}