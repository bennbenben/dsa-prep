package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SurroundedRegionsTest {

  private final SurroundedRegions surroundedRegions = new SurroundedRegions();
  
  @Test
  void testSurroundedRegions1() {
    char[][] board = new char[][] {
      {'X','X','X','X'},
      {'X','O','O','X'},
      {'X','X','O','X'},
      {'X','O','X','X'}
    };

    char[][] expected = new char[][] {
      {'X','X','X','X'},
      {'X','X','X','X'},
      {'X','X','X','X'},
      {'X','O','X','X'}
    };

    this.surroundedRegions.solveDfs(board);
    Assertions.assertArrayEquals(expected, board);
  }
  
  @Test
  void testSurroundedRegions2() {
    char[][] board = new char[][] {
        new char[] {'X'}
    };
    
    char[][] expected = new char[][] {
      new char[] {'X'}
    };
    
    this.surroundedRegions.solveDfs(board);
    Assertions.assertArrayEquals(expected, board);
  }
}
