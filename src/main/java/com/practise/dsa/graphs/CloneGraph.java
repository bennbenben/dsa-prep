package com.practise.dsa.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CloneGraph {
  
  public static class Node {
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

  public Node cloneGraph(Node node) {
    if (node == null) {
      return null;
    }
    
    Map<Node, Node> clonesMap = new HashMap<Node, Node>();
    Queue<Node> queue = new LinkedList<CloneGraph.Node>();
    queue.offer(node);
    
    while (!queue.isEmpty()) {
      Node currentNode = queue.poll();
      
      // if hashMap dun contain currentNode
      if (!clonesMap.containsKey(currentNode)) { 
        Node cloneNode = new Node(currentNode.val);
        clonesMap.put(currentNode, cloneNode);
      
      // if hashMap contains currentNode, skip this node (probably created before) 
      } else {
        continue;
      }
      
      for (Node neighbour : currentNode.neighbors) {
        queue.offer(neighbour);
      }
    }
    
    // either do the below, or for-loop thru the Map to construct neighbours
    /*
     * Set<Node> visitedSet = new HashSet<Node>(); queue.offer(node);
     * visitedSet.add(node);
     * 
     * while (!queue.isEmpty()) { Node currentNode = queue.poll(); Node
     * clonedCurrentNode = clonesMap.get(currentNode);
     * 
     * for (Node neighbour : currentNode.neighbors) {
     * clonedCurrentNode.neighbors.add(clonesMap.get(neighbour)); if
     * (!visitedSet.contains(neighbour)) { visitedSet.add(neighbour);
     * queue.offer(neighbour); } } }
     */
    
    // for-loop thru Map to construct neighbours
    for (Map.Entry<Node, Node> entry : clonesMap.entrySet()) {
      Node currentNode = entry.getKey();
      Node clonedCurrentNode = entry.getValue();
      
      for (Node neighbour : currentNode.neighbors) {
        clonedCurrentNode.neighbors.add(clonesMap.get(neighbour));
      }
    }
    
    return clonesMap.get(node);
  }
}
