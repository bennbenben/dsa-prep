package com.practise.dsa.backtracking;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WordSearchTest {

  private final WordSearch wordSearch = new WordSearch();
  
  @Test
  void testWordSearch1() {
    char[][] board = {
        {'A', 'B', 'C', 'D'},
        {'S', 'A', 'A', 'T'},
        {'A', 'C', 'A', 'E'}
    };
    String word = "CAT";
    Assertions.assertTrue(this.wordSearch.exist(board, word));
  }
  
  @Test
  void testWordSearch2() {
    char[][] board = {
        {'A', 'B', 'C', 'D'},
        {'S', 'A', 'A', 'T'},
        {'A', 'C', 'A', 'E'}
    };
    String word = "BAT";
    Assertions.assertFalse(this.wordSearch.exist(board, word));
  }
}
