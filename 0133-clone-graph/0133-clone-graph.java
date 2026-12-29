/*
// Definition for a Node.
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

import java.util.*;
class Solution {
    public Node cloneGraph(Node node) {
        Queue<Node> q = new LinkedList<>();
        HashMap<Node, Node> map = new HashMap<>();

        //시작 노드 넣기
        q.offer(node);

        if(node == null) return null;
        while(!q.isEmpty()){
            //큐에서 노드를 꺼냄
            Node dummy = q.poll();

            //새로운 노드를 만듦
            Node n;
            if(!map.containsKey(dummy)){
                n = new Node(dummy.val);
                map.put(dummy,n);
            }else{
                n = map.get(dummy);
            }

            //해당 이웃 노드들을 저장해야됨
            List<Node> arr = new ArrayList<>();
            for(Node i : dummy.neighbors){
                //있는 경우 그냥 저장하면 됨
                if(map.containsKey(i)){
                    arr.add(map.get(i));
                }else{
                    //없는 경우 노드를 만든 후 저장
                    Node j = new Node(i.val);
                    map.put(i, j);
                    arr.add(map.get(i));
                    q.offer(i);
                }
            }

            n.neighbors = arr;
        }

        return map.get(node);
    }
}