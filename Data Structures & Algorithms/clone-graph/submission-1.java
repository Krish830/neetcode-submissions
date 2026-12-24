
class Solution {
    private final Map<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        Node cloneNode = new Node(node.val);
        map.put(node, cloneNode);
        dfs(node, cloneNode);
        return cloneNode;
    }

    private void dfs(Node node, Node cloneNode) {
        for (Node neighbor : node.neighbors) {
            if (!map.containsKey(neighbor)) {
                Node cloneNeighbor = new Node(neighbor.val);
                map.put(neighbor, cloneNeighbor);
                cloneNode.neighbors.add(cloneNeighbor);
                dfs(neighbor, cloneNeighbor);
            } else {
                cloneNode.neighbors.add(map.get(neighbor));
            }
        }
    }
}