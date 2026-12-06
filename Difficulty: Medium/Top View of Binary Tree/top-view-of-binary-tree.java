/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */
class Pair{
    Node node;
    int dist;
        Pair(Node node,int dist){
            this.node=node;
            this.dist=dist;
        }
}

class Solution {
    public ArrayList<Integer> topView(Node root) {
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> ans=new ArrayList<>();
        if(root==null) return ans;
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(root,0));
        int maxDist=Integer.MIN_VALUE;
        int minDist=Integer.MAX_VALUE;
        while(q.size()>0){
            Pair top=q.remove();
            Node node=top.node;
            int dist=top.dist;
            maxDist=Math.max(maxDist,dist);
            minDist=Math.min(minDist,dist);
            if(!map.containsKey(dist)) map.put(dist,node.data);
            if(node.left!=null) q.add(new Pair(node.left,dist-1));
            if(node.right!=null) q.add(new Pair(node.right,dist+1));
        }
        for(int i=minDist;i<=maxDist;i++){
            ans.add(map.get(i));
        }
        return ans;
    }
}