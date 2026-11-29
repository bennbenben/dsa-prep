package com.practise.dsa.backtracking;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NQueensTest {

  private final NQueens nQueens = new NQueens();
  
  @Test
  void testNQueens1() {
    int n = 4;
    List<List<String>> expected = List.of(
        List.of(
            ".Q..",
            "...Q",
            "Q...",
            "..Q."
            ),
        List.of(
            "..Q.",
            "Q...",
            "...Q",
            ".Q.."
            )
        );
    List<List<String>> actual = this.nQueens.solveNQueens(n);
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
  
  @Test
  void testNQueens2() {
    int n = 1;
    List<List<String>> expected = List.of(
        List.of("Q")
        );
    List<List<String>> actual = this.nQueens.solveNQueens(n);
    Assertions.assertEquals(expected.size(), actual.size());
    Assertions.assertEquals(Set.copyOf(expected), Set.copyOf(actual));
  }
}
