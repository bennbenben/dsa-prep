package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MaxAreaOfIslandTest {

  private final MaxAreaOfIsland maxAreaOfIsland = new MaxAreaOfIsland();
  
  @Test
  void testMaxAreaOfIsland1() {
    int[][] grid = new int[][] {
        new int[] {0,1,1,0,1},
        new int[] {1,0,1,0,1},
        new int[] {0,1,1,0,1},
        new int[] {0,1,0,0,1}
    };
    
    int expected = 6;
    int actualDfs = this.maxAreaOfIsland.maxAreaOfIslandDfs(grid);
    int actualBfs = this.maxAreaOfIsland.maxAreaOfIslandBfs(grid);
    Assertions.assertEquals(expected, actualDfs);
    Assertions.assertEquals(expected, actualBfs);
  }
}
