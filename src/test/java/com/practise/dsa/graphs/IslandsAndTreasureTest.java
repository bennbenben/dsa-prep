package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IslandsAndTreasureTest {

  private final IslandsAndTreasure islandsAndTreasure = new IslandsAndTreasure();

  @Test
  void testIslandsAndTreasure1() {
    int[][] grid = new int[][] {
      {2147483647, -1, 0, 2147483647},
      {2147483647, 2147483647, 2147483647, -1},
      {2147483647, -1, 2147483647, -1},
      {0, -1, 2147483647, 2147483647}
    };
    int[][] expected = new int[][] {
      {3, -1, 0, 1},
      {2, 2, 1, -1},
      {1, -1, 2, -1},
      {0, -1, 3, 4}
    };

    this.islandsAndTreasure.islandsAndTreasure(grid);
    Assertions.assertArrayEquals(expected, grid);
  }

  @Test
  void testIslandsAndTreasure2() {
    int[][] grid = new int[][] {
      {0, -1},
      {2147483647, 2147483647}
    };
    int[][] expected = new int[][] {
      {0, -1},
      {1, 2}
    };

    this.islandsAndTreasure.islandsAndTreasure(grid);
    Assertions.assertArrayEquals(expected, grid);
  }

}
