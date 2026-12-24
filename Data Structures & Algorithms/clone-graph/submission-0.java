/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    HashMap<Node, Node> map=new HashMap<>();
    public void dfs(Node node, Node clone_node) { 

        for(Node n: node.neighbors) { 
         if(map.get(n) == null) { // if the map doesn't have the node's neighbor, then only we will create a new node and then add it to the map, and then link it as the cloned node's neighbor
            Node clone= new Node(n.val);   // clone the given node neighbor
            map.put(n, clone);            // store the cloned neighbor in the map
            clone_node.neighbors.add(clone); // then link the cloned neighbor with the inital clone node        
            dfs(n,clone);
         }   
            else 
            clone_node.neighbors.add(map.get(n));
        }
        
    }
    public Node cloneGraph(Node node) {
        if(node==null) {
             return null;
        }
        // first clone the first given node 
        Node clone_node= new Node(node.val) ; 
        map.put(node, clone_node); 
        dfs(node, clone_node);
        return clone_node;
    }
}