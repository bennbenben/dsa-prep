package com.practise.dsa.graphs;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PacificAtlanticWaterFlowTest {

  private final PacificAtlanticWaterFlow pacificAtlanticWaterFlow = new PacificAtlanticWaterFlow();

  @Test
  void testPacificAtlanticDfs1() {
    int[][] heights = new int[][] {
      {4, 2, 7, 3, 4},
      {7, 4, 6, 4, 7},
      {6, 3, 5, 3, 6}
    };
    List<List<Integer>> expected = List.of(
      List.of(0, 2),
      List.of(0, 4),
      List.of(1, 0),
      List.of(1, 1),
      List.of(1, 2),
      List.of(1, 3),
      List.of(1, 4),
      List.of(2, 0)
    );

    List<List<Integer>> actual = this.pacificAtlanticWaterFlow.pacificAtlanticDfs(heights);
    Assertions.assertEquals(expected, actual);
  }

  @Test
  void testPacificAtlanticDfs2() {
    int[][] heights = new int[][] {
      {1},
      {1}
    };
    List<List<Integer>> expected = List.of(
      List.of(0, 0),
      List.of(1, 0)
    );

    List<List<Integer>> actual = this.pacificAtlanticWaterFlow.pacificAtlanticDfs(heights);
    Assertions.assertEquals(expected, actual);
  }

}
