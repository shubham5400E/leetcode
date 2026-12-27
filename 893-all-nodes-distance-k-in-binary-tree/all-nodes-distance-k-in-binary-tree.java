/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
     Map<TreeNode, TreeNode> parent=new HashMap<>();
     addParent(root,parent);
     Set<TreeNode> visited=new HashSet<>();
     Queue<TreeNode> q=new LinkedList<>();
     q.add(target);
     visited.add(target);
     int dis=0;
     while(!q.isEmpty()){
        int size=q.size();
        if(dis==k){
            List<Integer> ls=new ArrayList<>();
            while(!q.isEmpty()){
                ls.add(q.poll().val);
            }
            return ls;
        }
        for(int i=0;i<size;i++){
            TreeNode curr=q.poll();
            if(curr.left!=null && visited.add(curr.left)){
                q.add(curr.left);
            }
            if(curr.right!=null && visited.add(curr.right)){
                q.add(curr.right);
            }
            TreeNode p=parent.get(curr);
            if(p!=null && visited.add(p)){
                q.add(p);
            }
        }
        dis++;
     }
     return new ArrayList<>();
    }
    void addParent(TreeNode root,Map<TreeNode,TreeNode> map){
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            if(node.left!=null){
                q.add(node.left);
                map.put(node.left,node);
            }
            if(node.right!=null){
                q.add(node.right);
                map.put(node.right,node);
            }
        }
    }
}