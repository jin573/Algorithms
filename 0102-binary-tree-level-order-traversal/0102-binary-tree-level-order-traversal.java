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
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2;


        q.offer(root);

        if(root!=null){
            arr1.add(root.val);
            list.add(arr1);
        }else{
            return list;
        }
        
        while(!q.isEmpty()){

            int size = q.size();
            arr2 = new ArrayList<>();

            for(int i = 0; i<size; i++){
                TreeNode tr = q.poll();

                if(tr.left != null){
                    q.offer(tr.left);
                    arr2.add(tr.left.val);
                }

                if(tr.right != null){
                    q.offer(tr.right);
                    arr2.add(tr.right.val);
                }

            }
        
            if(!arr2.isEmpty()){
                list.add(arr2);
            }

        }

        return list;
    }
}