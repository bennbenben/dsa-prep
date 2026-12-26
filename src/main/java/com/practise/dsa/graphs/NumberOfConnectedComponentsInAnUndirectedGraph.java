package com.practise.dsa.graphs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class NumberOfConnectedComponentsInAnUndirectedGraph {
  
  Map<Integer, List<Integer>> edgesMap = new HashMap<Integer, List<Integer>>();
  Set<Integer> visited = new HashSet<Integer>();
  private int numberOfIslands = 0;
  
  public int countComponentsDfs(int n, int[][] edges) {
    
    for (int i=0; i<n; i++) {
      List<Integer> edgeNeighboursList = new ArrayList<Integer>();
      this.edgesMap.put(i, edgeNeighboursList);
    }
    
    for (int[] edgeNeighbour : edges) {
      int edgeA = edgeNeighbour[0]; int edgeB = edgeNeighbour[1];
      List<Integer> edgeNeighbourAList = this.edgesMap.get(edgeA);
      edgeNeighbourAList.add(edgeB);
      
      List<Integer> edgeNeighbourBList = this.edgesMap.get(edgeB);
      edgeNeighbourBList.add(edgeA);
    }
    
    for (int i=0; i<n; i++) {
      if (this.visited.contains(i)) {
        continue;  
      } else {
        this.numberOfIslands += 1;
        this.dfs(i);
      }
    }
    
    return this.numberOfIslands;
  }
  
  private void dfs(int node) {
    if (this.visited.contains(node)) {
      return;
    }
    
    this.visited.add(node);
    
    List<Integer> edgeNeighboursList = this.edgesMap.get(node);
    for (Integer neighbour : edgeNeighboursList) {
      this.dfs(neighbour);
    }
  }
  
  private int[] parent;
  private int[] size;
  
  public int countComponentsUnionFind(int n, int[][] edges) {
    this.parent = new int[n];
    this.size = new int[n];
    
    for (int i=0; i<this.parent.length; i++) {
      this.parent[i] = i;
      this.size[i] = 1;
    }
    
    for (int[] edge : edges) {
      int edgeA = edge[0]; int edgeB = edge[1];
      this.union(edgeA, edgeB);
    }
    
    int components = 0;
    for (int i=0; i<n; i++) {
      if (parent[i] == i) {
        components += 1;
      }
    }
    
    return components;
  }
  
  private void union(int a, int b) {
    int rootA = this.findRootRecursive(a);
    int rootB = this.findRootRecursive(b);
    
    if (rootA == rootB) {
      return;
    }
    
    if (this.size[rootA] >= this.size[rootB]) {
      this.parent[rootB] = rootA;
      this.size[rootA] += this.size[rootB];
    } else {
      this.parent[rootA] = rootB;
      this.size[rootB] += this.size[rootA];
    }
  }
  
  private int findRootRecursive(int node) {
    int parentNode = this.parent[node];
    if (this.parent[node] != node) {
      int root = this.findRootRecursive(parentNode);
      this.parent[node] = root;
    }
    return this.parent[node];
  }
  
}
