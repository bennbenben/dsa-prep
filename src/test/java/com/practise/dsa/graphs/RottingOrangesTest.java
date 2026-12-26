package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RottingOrangesTest {

  private final RottingOranges rottingOranges = new RottingOranges();
  
  @Test
  void testRottingOranges1() {
    int[][] grid = new int[][] {
      {1,1,0},
      {0,1,1},
      {0,1,2}
    };
    int expected = 4;
    int actual = this.rottingOranges.orangesRotting(grid);
    Assertions.assertEquals(expected, actual);
  }
  
  @Test
  void testRottingOranges2() {
    int[][] grid = new int[][] {
      {1,0,1},
      {0,2,0},
      {1,0,1}
    };
    int expected = -1;
    int actual = this.rottingOranges.orangesRotting(grid);
    Assertions.assertEquals(expected, actual);
  }
}
