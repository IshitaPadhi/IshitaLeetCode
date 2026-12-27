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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result=new ArrayList<>();
        if(root==null){
            return result;//return empty result if the tree is empty
        }
        Queue<TreeNode> queue=new LinkedList<>(); //Queue to store nodes(their value,left child and right child)
        queue.add(root);
        while(!queue.isEmpty()){//jab tak queue empty nahi hota tab tak
            List<Integer> level=new ArrayList<>(); //list to store current level values;
            int size=queue.size(); //to keep a track of nodes of current level
            //processing the current level nodes
            for(int i=0;i<size;i++){
                TreeNode node= queue.poll(); //pop karo from queue(first node)
                level.add(node.val);
                //if there is a left child,add it to queue
                if(node.left!=null){
                    queue.add(node.left);
                }
                //if there is a right child,add it to queue
                if(node.right!=null){
                    queue.add(node.right);
                }


            }
           result.add(level); //add the level elements in result after completion of a level
        }
        return result;
    }
}