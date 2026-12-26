package com.practise.dsa.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ValidGraphTree {
  
  Map<Integer, List<Integer>> edgesMap = new HashMap<Integer, List<Integer>>();
  Set<Integer> visiting = new HashSet<Integer>();
  private boolean hasCycle = false;
  
  public boolean validTreeDfs(int n, int[][] edges) {
    for (int i=0; i<n; i++) {
      this.edgesMap.put(i, new ArrayList<Integer>());
    }
    
    for (int[] edge : edges) {
      List<Integer> edgeA = this.edgesMap.get(edge[0]);
      edgeA.add(edge[1]);
      
      List<Integer> edgeB = this.edgesMap.get(edge[1]);
      edgeB.add(edge[0]);
    }
    
    this.dfs(0, -1);
    
    if (this.hasCycle == false && this.visiting.size()==n) {
      return true;
    } else {
      return false;
    }
    
  }
  
  private void dfs(int edge, int prevEdge) {
    if (this.visiting.contains(edge)) {
      this.hasCycle = true;
      return;
    }
    
    this.visiting.add(edge); 
    List<Integer> edgeNeighbours = this.edgesMap.get(edge); 
    for (Integer edgeNeighbour : edgeNeighbours) {
      if (edgeNeighbour == prevEdge) {
        continue;
      }
      
      this.dfs(edgeNeighbour, edge); 
    }
  }
  
  int[] parent = new int[] {};
  int[] size = new int[] {};
  
  public boolean validTreeUnionFind(int n, int[][] edges) {
    this.parent = new int[n];
    this.size = new int[n];
    
    for (int i=0; i<n; i++) {
      this.parent[i] = i;
      this.size[i] = 1;
    }
    
    for (int[] edge : edges) {
      int edgeA = edge[0];
      int edgeB = edge[1];
      this.unionFind(edgeA, edgeB);
      if (this.hasCycle == true) {
        return false;
      }
    }
    
    int components = 0;
    for (int i=0; i<n; i++) {
      if (this.parent[i] == i) {
        components += 1;
      }
    }
    
    if (components == 1) {
      return true;
    } else {
      return false;
    }
  }
  
  private void unionFind(int a, int b) {
    int rootA = this.unionFindRoot(a);
    int rootB = this.unionFindRoot(b);
    
    if (rootA == rootB) {
      this.hasCycle = true;
      return;
    }
    
    if (size[rootA] >= size[rootB]) {
      this.parent[rootB] = rootA;
      this.size[rootA] += this.size[rootB];
    } else {
      this.parent[rootA] = rootB;
      this.size[rootB] += this.size[rootA];
    }
    return;
  }
  
  private int unionFindRoot(int node) {
    int parentNode = this.parent[node];
    while (parentNode != node) {
      node = parentNode;
      parentNode = this.parent[node];
    }
    
    return parentNode;
  }
}
