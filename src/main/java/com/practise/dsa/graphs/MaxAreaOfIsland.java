package com.practise.dsa.graphs;

import java.util.LinkedList;
import java.util.Queue;

public class MaxAreaOfIsland {
  
  private int maxArea;
  private int[][] grid;
  
  // DFS - Recursive
  public int maxAreaOfIslandDfs(int[][] grid) {
    this.maxArea = 0;
    this.grid = grid;
    int xMax = grid.length; int yMax = grid[0].length;
    
    for (int x=0; x<xMax; x++) {
      for (int y=0; y<yMax; y++) {
        int islandArea = this.dfs(x, y, xMax, yMax);
        this.maxArea = Math.max(islandArea, this.maxArea);
      }
    }
    return this.maxArea;
  }
  
  private int dfs(int x, int y, int xMax, int yMax) {
    if (x<0 || y<0 || x>=xMax || y>=yMax) {
      return 0;
    }
    
    if (this.grid[x][y] == 1) {
      this.grid[x][y] = 0;
      int left = this.dfs(x-1, y, xMax, yMax);
      int right = this.dfs(x+1, y, xMax, yMax);
      int up = this.dfs(x, y+1, xMax, yMax);
      int down = this.dfs(x, y-1, xMax, yMax);
      
      int islandArea = 1 + left + right + up + down;
      return islandArea;
    
    } else {
      return 0;
    }
  }
  
  // BFS - Iterative
  public int maxAreaOfIslandBfs(int[][] grid) {
    this.maxArea = 0;
    this.grid = grid;
    
    for (int x=0; x<grid.length; x++) {
      for (int y=0; y<grid[x].length; y++) {
        if (this.grid[x][y] == 1) {
          int islandArea = this.bfs(x, y, grid.length, grid[x].length);
          this.maxArea = Math.max(this.maxArea, islandArea);  
        }
      }
    }
    
    return this.maxArea;
  }
  
  private int bfs(int x, int y, int xMax, int yMax) {
    int area = 0;
    
    Queue<int[]> queue = new LinkedList<int[]>();
    queue.offer(new int[] {x, y}); 
    this.grid[x][y] = 0; 
    area += 1;
    
    while (!queue.isEmpty()) {
      int[] coordinate = queue.poll();
      x = coordinate[0]; y = coordinate[1]; 
      
      if (x+1 < xMax && this.grid[x+1][y] == 1) { // down
        this.grid[x+1][y] = 0; 
        area += 1;
        queue.offer(new int[] {x+1, y});
      }
      
      if (x-1 >= 0 && this.grid[x-1][y] == 1) { // up
        this.grid[x-1][y] = 0; 
        area += 1;
        queue.offer(new int[] {x-1, y});
      }
        
      if (y-1 >= 0 && this.grid[x][y-1] == 1) { // left
        this.grid[x][y-1] = 0; 
        area += 1;
        queue.offer(new int[] {x, y-1});
      }
      
      if (y+1 < yMax && this.grid[x][y+1] == 1) { // right
        this.grid[x][y+1] = 0; 
        area += 1;
        queue.offer(new int[] {x, y+1});
      }
    }
    
    return area;
  }
  
}
