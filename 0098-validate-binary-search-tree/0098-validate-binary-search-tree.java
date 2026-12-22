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
    public boolean isValidBST(TreeNode root) {
        //내가 왼쪽에 있다면 -> root 보다 작아야된다
        //내가 오른쪽에 있다면 -> root 보다 커야된다

        return check(root.left, Long.MIN_VALUE, root.val) && check(root.right, root.val, Long.MAX_VALUE);
    }

    public boolean check(TreeNode node, long min, long max){
        if(node == null){
            return true;
        }
        
        if(node.val > min && node.val < max){
            return check(node.left, min, node.val) && check(node.right, node.val, max);
        }else{
            return false;
        }
    }
}