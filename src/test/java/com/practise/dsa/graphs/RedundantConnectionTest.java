package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RedundantConnectionTest {

  private final RedundantConnection redundantConnection = new RedundantConnection();
  
  @Test
  void testRedundantConnection1() {
    int[][] edges = new int[][] {
      {1,2},
      {1,3},
      {3,4},
      {2,4}
    };
    
    int[] redundantEdgeDfs = this.redundantConnection.findRedundantConnectionDfs(edges);
    int[] expected = new int[] {2,4};
    Assertions.assertArrayEquals(expected, redundantEdgeDfs);
  }
  
  @Test
  void testRedundantConnection2() {
    int[][] edges = new int[][] {
      {1,2},
      {1,3},
      {1,4},
      {3,4},
      {4,5}
    };
    
    int[] redundantEdgeDfs = this.redundantConnection.findRedundantConnectionDfs(edges);
    int[] expected = new int[] {3,4};
    Assertions.assertArrayEquals(expected, redundantEdgeDfs);
  }
}
