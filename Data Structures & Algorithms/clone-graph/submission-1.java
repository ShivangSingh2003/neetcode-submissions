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
    public Node cloneGraph(Node node) {
        if(node == null)
            return null;

        if(node.neighbors.size() == 0)
            return new Node(node.val);

        return helper(node);
    }

    public Node helper(Node node){
        Queue<Node> q = new ArrayDeque<>();
        HashMap<Integer, Node> map = new HashMap<>();
        q.add(node);
        while(!q.isEmpty()){
            Node original = q.remove();
            Node duplicate;
            if(!map.containsKey(original.val))
                duplicate = new Node(original.val);
            else
                duplicate = map.get(original.val);
            map.put(duplicate.val, duplicate);
            List<Node> neighborList = original.neighbors;
            for(Node itr : neighborList){
                if(!map.containsKey(itr.val)){
                    Node temp = new Node(itr.val);
                    map.put(itr.val, temp);
                    q.add(itr);
                    duplicate.neighbors.add(temp);
                }
                else{
                    duplicate.neighbors.add(map.get(itr.val));
                }
            }
        }
        
        return map.get(1);
    }

}