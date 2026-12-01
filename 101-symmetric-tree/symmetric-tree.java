class Solution {
    public boolean invert(TreeNode left,TreeNode right){
        if(left==null && right==null)return true;
        if(left==null || right==null)return false;
        if(left.val !=right.val)return false;
        return invert(left.left,right.right) && invert(left.right,right.left);
    }
    public boolean isSymmetric(TreeNode root) {
        if(root==null)return true;
         return invert(root.left,root.right);
    }
}