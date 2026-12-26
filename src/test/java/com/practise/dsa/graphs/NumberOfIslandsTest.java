package com.practise.dsa.graphs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NumberOfIslandsTest {

  private final NumberOfIslands numberOfIslands = new NumberOfIslands();

  @Test
  void testNumberOfIslands1() {
    char[][] grid = new char[][] { 
      new char[] { '0','1','1','1','0' }, 
      new char[] { '0','1','0','1','0'}, 
      new char[] { '1','1','0','0','0' },
      new char[] { '0','0','0','0','0' } 
      };
    
    int expected = 1;
    int actualDfs = this.numberOfIslands.numIslandsDfs(copyGrid(grid));
    int actualBfs = this.numberOfIslands.numIslandsBfs(copyGrid(grid));
    
    Assertions.assertEquals(expected, actualDfs, "Error in testNumberOfIslands1.actualDfs");
    Assertions.assertEquals(expected, actualBfs, "Error in testNumberOfIslands1.actualBfs");
  }
  
  @Test
  void testNumberOfIslands2() {
    char[][] grid = new char[][] { 
      new char[] { '1','1','0','0','1' }, 
      new char[] { '1','1','0','0','1'}, 
      new char[] { '0','0','1','0','0' },
      new char[] { '0','0','0','1','1' } 
      };
    
    int expected = 4;
    int actualDfs = this.numberOfIslands.numIslandsDfs(copyGrid(grid));
    int actualBfs = this.numberOfIslands.numIslandsBfs(copyGrid(grid));
    
    Assertions.assertEquals(expected, actualDfs, "Error in testNumberOfIslands2.actualDfs");
    Assertions.assertEquals(expected, actualBfs, "Error in testNumberOfIslands2.actualBfs");
  }

  private char[][] copyGrid(char[][] grid) {
    char[][] copy = new char[grid.length][];
    for (int i = 0; i < grid.length; i++) {
      copy[i] = grid[i].clone();
    }
    return copy;
  }
}
