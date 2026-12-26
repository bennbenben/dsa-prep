package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NumberOfConnectedComponentsInAnUndirectedGraphTest {

  private final NumberOfConnectedComponentsInAnUndirectedGraph graph = new NumberOfConnectedComponentsInAnUndirectedGraph();
  
  @Test
  void testNumberOfConnectedComponentsInAnUndirectedGraph1() {
    int n = 5;
    int[][] edges = new int[][] {
      {0,1},
      {1,2},
      {3,4}
    };
    int actualDfs = this.graph.countComponentsDfs(n, edges);
    int actualUnionFind = this.graph.countComponentsUnionFind(n, edges);
    int expected = 2;
    
    Assertions.assertEquals(expected, actualDfs, "Error in testNumberOfConnectedComponentsInAnUndirectedGraph1Dfs");
    Assertions.assertEquals(expected, actualUnionFind, "Error in testNumberOfConnectedComponentsInAnUndirectedGraph1UnionFind");
  }
  
  @Test
  void testNumberOfConnectedComponentsInAnUndirectedGraph2() {
    int n = 5;
    int[][] edges = new int[][] {
      {0,1},
      {1,2},
      {2,3},
      {3,4}
    };
    int actualDfs = this.graph.countComponentsDfs(n, edges);
    int actualUnionFind = this.graph.countComponentsUnionFind(n, edges);
    int expected = 1;
    
    Assertions.assertEquals(expected, actualDfs, "Error in testNumberOfConnectedComponentsInAnUndirectedGraph2Dfs");
    Assertions.assertEquals(expected, actualUnionFind, "Error in testNumberOfConnectedComponentsInAnUndirectedGraph1UnionFind");
  }
}
