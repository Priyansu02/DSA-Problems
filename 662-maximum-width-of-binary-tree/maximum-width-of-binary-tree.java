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
    class Pair{
        TreeNode node;
        int idx;
        Pair(TreeNode node,int idx){
            this.idx=idx;
            this.node= node;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null)return 0;

        Queue<Pair> q= new LinkedList<>();
        q.add( new Pair(root, 0));
        int maxW=0;
        while(!q.isEmpty()){
           
            int s=q.size();
            int lefti=0;
            int righti=0;

            for(int i=0;i< s;i++){
                Pair curr=q.remove();

                TreeNode n=curr.node;
                int idx=curr.idx;

                if(i==0){
                    lefti=idx;
                }

                if(i == s-1){
                    righti=idx;
                }

                if(n.left != null)q.add(new Pair(n.left, idx*2+1));
                if(n.right != null)q.add(new Pair(n.right, idx*2+2));
            }

            maxW=Math.max(maxW, righti-lefti+1);
        }

        return maxW;

    }
}