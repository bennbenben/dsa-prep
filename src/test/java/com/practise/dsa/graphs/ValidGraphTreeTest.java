package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ValidGraphTreeTest {

  private final ValidGraphTree validGraphTree = new ValidGraphTree();

  @Test
  void testValidTree1() {
    int n = 5;
    int[][] edges = new int[][] {
      {0, 1},
      {0, 2},
      {0, 3},
      {1, 4}
    };

    boolean actualDfs = this.validGraphTree.validTreeDfs(n, edges);
    Assertions.assertTrue(actualDfs, "Error in testValidTree1.validTreeDfs");
    
    boolean actualUnionFind = this.validGraphTree.validTreeUnionFind(n, edges);
    Assertions.assertTrue(actualUnionFind, "Error in testValidTree1.validTreeUnionFind");
  }

  @Test
  void testValidTree2() {
    int n = 5;
    int[][] edges = new int[][] {
      {0, 1},
      {1, 2},
      {2, 3},
      {1, 3},
      {1, 4}
    };

    boolean actualDfs = this.validGraphTree.validTreeDfs(n, edges);
    Assertions.assertFalse(actualDfs, "Error in testValidTree2.validTreeDfs");
    
    boolean actualUnionFind = this.validGraphTree.validTreeUnionFind(n, edges);
    Assertions.assertFalse(actualUnionFind, "Error in testValidTree2.validTreeUnionFind");
  }

}
