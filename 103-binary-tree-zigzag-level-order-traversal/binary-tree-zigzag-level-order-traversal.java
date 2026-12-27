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
       List<List<Integer>> result=new ArrayList<>(); //result to return ans
        if(root==null){ //if tree is empty then return empty list
            return result;
        }
        Queue<TreeNode> queue=new LinkedList<>(); //queue to add tree nodes
        queue.add(root); //first we add the first node to the queue
        boolean flag=false; //flags to map alternate levels
        while(!queue.isEmpty()){//jab tak queue empty nahi hota tab tak
            int size=queue.size(); //in order to map the size and elements are added level wise
            List<Integer> level=new ArrayList<>();
            Stack<Integer>st = new Stack<>(); //stack for reversal of alternate level nodes
            for(int i=0;i<size;i++){
            TreeNode node= queue.poll();
            if(flag){
                st.push(node.val); //if flag is true (alternate level) we add the elements to stack
            }else{ //or else we directly add them to level like normal level order traversal
                level.add(node.val);
            }
            if(node.left!=null){//add left and right children to queue
                queue.add(node.left);
            }
             if(node.right!=null){
                queue.add(node.right);
            }


            }
            flag=!flag;//after the completion of a level we reverse the flag 
            while(!st.isEmpty()){//jab tak stack empty nahi hain tab tak we add the elements to level by popping so that order is reversed
                level.add(st.pop());
            }
            result.add(level); //we add level elements to result list 

        }
        return result;
    }
}