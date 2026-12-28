/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {//SC is O(N) worst case in case of a skewed tree and TC is O(n) as well as we are visiting the nodes and recursively calling LCA function there 
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null){
            return null;
        }
        if(root==p || root==q){
            return root; //agar root hi p ya q hai then we return root because that only will be the LCA agar uske neeche ke subtree me hoga p yq q to we don't need to check it 
        }
        //keeping a track of values coming from left and right
        TreeNode leftLCA=lowestCommonAncestor(root.left,p,q);
        TreeNode rightLCA=lowestCommonAncestor(root.right,p,q);
        //there are 4 cases- if we get null from both left and right then we return null, if we get a valid value from either of the sides then we return the valid value and if we get valid value from both the sides that means the node we are on , that itself is our LCA
        if(leftLCA!=null && rightLCA!=null){
            return root;
        }else if(leftLCA !=null){
            return leftLCA;
        }else{
            return rightLCA;
        }

        
    }
}